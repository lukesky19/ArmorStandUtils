/*
    ArmorStandUtils adds a command to toggle an armor stand's arm and base plate.
    Copyright (C) 2026 lukeskywlker19

    This program is free software: you can redistribute it and/or modify
    it under the terms of the GNU Affero General Public License as published
    by the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    This program is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU Affero General Public License for more details.

    You should have received a copy of the GNU Affero General Public License
    along with this program.  If not, see <https://www.gnu.org/licenses/>.
*/
package com.github.lukesky19.armorstandutils.command;

import com.github.lukesky19.armorstandutils.integration.BentoBoxHook;
import com.github.lukesky19.armorstandutils.integration.HookManager;
import com.github.lukesky19.armorstandutils.locale.Locale;
import com.github.lukesky19.armorstandutils.locale.LocaleManager;
import com.github.lukesky19.skylib.common.api.adventure.AdventureUtility;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import world.bentobox.bentobox.api.user.User;
import world.bentobox.bentobox.database.objects.Island;
import world.bentobox.bentobox.lists.Flags;

import java.util.Optional;

/**
 * This class creates the command to toggle an armor stand's arms and baseplate.
 */
public class ArmorStandCommand {
    private final @NonNull LocaleManager localeManager;
    private final @NonNull HookManager hookManager;

    /**
     * Constructor
     * @param localeManager A {@link LocaleManager} instance.
     * @param hookManager A {@link HookManager} instance.
     */
    public ArmorStandCommand(@NonNull LocaleManager localeManager, @NonNull HookManager hookManager) {
        this.localeManager = localeManager;
        this.hookManager = hookManager;
    }

    /**
     * Create the {@link LiteralCommandNode} of type {@link CommandSourceStack} for the armorstand command.
     * @return A {@link LiteralCommandNode} of type {@link CommandSourceStack} for the armorstand command.
     */
    public @NotNull LiteralCommandNode<CommandSourceStack> createCommand() {
        LiteralArgumentBuilder<CommandSourceStack> builder = Commands.literal("armorstand")
                .requires(ctx -> ctx.getSender().hasPermission("armorstand.commands.armorstand") && ctx.getSender() instanceof Player);

        builder.then(Commands.literal("help")
                .requires(ctx -> ctx.getSender().hasPermission("armorstand.commands.armorstand.help"))
                .executes(ctx -> {
                    Locale locale = localeManager.getConfiguration();
                    Player player = (Player) ctx.getSource().getSender();

                    for(String msg : locale.help()) {
                        player.sendMessage(AdventureUtility.deserialize(msg));
                    }

                    return 1;
                }));

        builder.then(Commands.literal("toggle")
                .requires(ctx -> ctx.getSender().hasPermission("armorstand.commands.armorstand.toggle"))
                .then(Commands.literal("arms")
                        .requires(ctx -> ctx.getSender().hasPermission("armorstand.commands.armorstand.toggle.arms"))
                        .executes(ctx -> {
                            Locale locale = localeManager.getConfiguration();
                            BentoBoxHook bentoBoxHook = hookManager.getHook(BentoBoxHook.class);
                            Player player = (Player) ctx.getSource().getSender();
                            Entity entity = player.getTargetEntity(3);

                            if(!(entity instanceof ArmorStand armorStand)) {
                                player.sendMessage(AdventureUtility.deserialize(locale.prefix() + locale.noArmorStandFound()));
                                return 0;
                            }

                            if(bentoBoxHook.isHooked()) {
                                User user = bentoBoxHook.getUser(player);
                                if(user != null) {
                                    Optional<Island> optionalIsland = bentoBoxHook.getIslandAtLocation(armorStand.getLocation());
                                    if(optionalIsland.isEmpty() || !optionalIsland.get().isAllowed(user, Flags.ARMOR_STAND)) {
                                        player.sendMessage(AdventureUtility.deserialize(locale.prefix() + locale.notAllowed()));
                                        return 0;
                                    }
                                }
                            }

                            armorStand.setArms(!armorStand.hasArms());

                            player.sendMessage(AdventureUtility.deserialize(locale.prefix() + locale.toggledArms()));

                            return 1;
                        })
                )

                .then(Commands.literal("plate")
                        .requires(ctx -> ctx.getSender().hasPermission("armorstand.commands.armorstand.toggle.plate"))
                        .executes(ctx -> {
                            Locale locale = localeManager.getConfiguration();
                            BentoBoxHook bentoBoxHook = hookManager.getHook(BentoBoxHook.class);
                            Player player = (Player) ctx.getSource().getSender();
                            Entity entity = player.getTargetEntity(3);

                            if(!(entity instanceof ArmorStand armorStand)) {
                                player.sendMessage(AdventureUtility.deserialize(locale.prefix() + locale.noArmorStandFound()));
                                return 0;
                            }

                            if(bentoBoxHook.isHooked()) {
                                User user = bentoBoxHook.getUser(player);
                                if(user != null) {
                                    Optional<Island> optionalIsland = bentoBoxHook.getIslandAtLocation(armorStand.getLocation());
                                    if(optionalIsland.isEmpty() || !optionalIsland.get().isAllowed(user, Flags.ARMOR_STAND)) {
                                        player.sendMessage(AdventureUtility.deserialize(locale.prefix() + locale.notAllowed()));
                                        return 0;
                                    }
                                }
                            }

                            armorStand.setBasePlate(!armorStand.hasBasePlate());

                            player.sendMessage(AdventureUtility.deserialize(locale.prefix() + locale.toggledPlate()));

                            return 1;
                        })
                )
        );

        return builder.build();
    }
}