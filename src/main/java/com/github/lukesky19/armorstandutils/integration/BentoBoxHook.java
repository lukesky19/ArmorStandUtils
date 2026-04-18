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
package com.github.lukesky19.armorstandutils.integration;

import com.github.lukesky19.skylib.common.api.integration.Hook;
import com.github.lukesky19.skylib.paper.api.plugin.SkyPlugin;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import world.bentobox.bentobox.BentoBox;
import world.bentobox.bentobox.api.user.User;
import world.bentobox.bentobox.database.objects.Island;
import world.bentobox.bentobox.managers.IslandsManager;

import java.util.Optional;

/**
 * This class manages interfacing with the BentoBox plugin.
 */
public class BentoBoxHook implements Hook {
    private final @NonNull SkyPlugin plugin;
    private @Nullable IslandsManager islandsManager;

    /**
     * Constructor
     * @param plugin A {@link SkyPlugin} instance.
     */
    public BentoBoxHook(@NonNull SkyPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void initialize() {
        Plugin plugin = this.plugin.getServer().getPluginManager().getPlugin("BentoBox");
        if(plugin != null && plugin.isEnabled()) {
            islandsManager = BentoBox.getInstance().getIslandsManager();
        }
    }

    @Override
    public boolean isHooked() {
        return islandsManager != null;
    }

    /**
     * Get the island at the location provided.
     * @param location The {@link Location}.
     * @return The {@link Optional} {@link Island}.
     */
    public @NonNull Optional<Island> getIslandAtLocation(@NonNull Location location) {
        if(islandsManager == null) return Optional.empty();

        return islandsManager.getIslandAt(location);
    }

    /**
     * Get the {@link User} for the player.
     * @param player The {@link Player}.
     * @return The {@link User}.
     */
    public @Nullable User getUser(@NonNull Player player) {
        if(!isHooked()) return null;

        return User.getInstance(player);
    }
}