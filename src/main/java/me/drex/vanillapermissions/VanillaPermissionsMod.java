package me.drex.vanillapermissions;

import com.mojang.brigadier.tree.CommandNode;
import me.drex.vanillapermissions.mixin.CommandNodeAccessor;
import me.drex.vanillapermissions.util.JoinCache;
//? if >= 26.4 {
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
import net.minecraft.IdentifierException;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.server.permissions.PermissionProviderCheck;
//? } else {
import me.drex.vanillapermissions.util.Permission;
import me.lucko.fabric.api.permissions.v0.Permissions;
import net.fabricmc.fabric.api.util.TriState;
//? }
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.Event;
import net.minecraft.commands.Commands;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.function.Predicate;

import static me.drex.vanillapermissions.util.Permission.build;

public class VanillaPermissionsMod implements ModInitializer {

    public static final String MOD_ID = "vanilla-permissions";
    public static final Identifier MODIFY_VANILLA_PERMISSIONS_PHASE = id("modify_vanilla_permissions");
    public static final Logger LOGGER = LogManager.getLogger();
    private static final Predicate<?> DEFAULT_ARGUMENT_PREDICATE = Commands.literal("test").getRequirement();

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.addPhaseOrdering(VanillaPermissionsMod.MODIFY_VANILLA_PERMISSIONS_PHASE, Event.DEFAULT_PHASE);
        CommandRegistrationCallback.EVENT.register(VanillaPermissionsMod.MODIFY_VANILLA_PERMISSIONS_PHASE, (dispatcher, registryAccess, environment) -> {
            for (CommandNode<CommandSourceStack> node : dispatcher.getRoot().getChildren()) {
                alterCommandChildNode(node.getName(), node);
            }
            LOGGER.info("Loaded Fabric Permissions");
        });
        JoinCache.initialize();
    }

    @SuppressWarnings("unchecked")
    private void alterCommandChildNode(String name, CommandNode<CommandSourceStack> commandNode) {
        LOGGER.debug("Alter command node {}", name);
        for (CommandNode<CommandSourceStack> child : commandNode.getChildren()) {
            alterCommandChildNode(build(name, child.getName()), child);
        }
        ((CommandNodeAccessor<CommandSourceStack>) commandNode).setRequirement(createPredicate(name, commandNode.getRequirement()));
    }

    private Predicate<CommandSourceStack> createPredicate(String name, Predicate<CommandSourceStack> fallback) {
        //? if >= 26.4 {
        String suffix = name.replace('.', '/').replace(':', '.').toLowerCase();
        try {
            Identifier permission = Identifier.withDefaultNamespace("command/").withSuffix(suffix);
            if (fallback instanceof PermissionProviderCheck<?>(PermissionCheck check)) {
                if (check instanceof PermissionCheck.AlwaysPass) {
                    return PermissionPredicates.require(permission, true);
                } else if (check instanceof PermissionCheck.Require(net.minecraft.server.permissions.Permission.HasCommandLevel(PermissionLevel level))) {
                    return PermissionPredicates.require(permission, level);
                }
            } else if (fallback == DEFAULT_ARGUMENT_PREDICATE) {
                return PermissionPredicates.require(permission, true);
            }
            LOGGER.debug("Unknown permission check {} for '{}'", fallback, name);
            return fallback;
        } catch (IdentifierException identifierException) {
            // Commands using special characters like '*', '=', ...
            LOGGER.debug("Invalid identifier suffix: {}", suffix);
            return fallback;
        }
        //? } else {
        /*return source -> {
            try {
                TriState triState = Permissions.getPermissionValue(source, Permission.COMMAND.formatted(name));
                return triState.orElseGet(() -> fallback.test(source));
            } catch (Throwable ignored) {
                // Fallback if permission check failed
                return fallback.test(source);
            }
        };*/
        //? }
    }

    public static Identifier id(String path) {
        //? if >= 1.21 {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
        //?} else {
        /*return new Identifier(MOD_ID, path);
        *///?}
    }

}
