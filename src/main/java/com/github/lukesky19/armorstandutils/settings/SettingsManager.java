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
package com.github.lukesky19.armorstandutils.settings;

import com.github.lukesky19.skylib.common.api.adventure.AdventureUtility;
import com.github.lukesky19.skylib.common.api.configuration.abstracts.SimpleConfigManager;
import com.github.lukesky19.skylib.common.api.plugin.ISkyPlugin;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.io.File;
import java.nio.file.Path;

/**
 * This class manages the plugin's settings.
 */
public class SettingsManager extends SimpleConfigManager<Settings> {
    /**
     * Constructor
     * @param plugin A {@link ISkyPlugin}.
     */
    public SettingsManager(@NonNull ISkyPlugin plugin) {
        super(plugin, Path.of(plugin.getDirectoryPath() + File.separator + "settings.yml"), Settings.class);
    }

    @Override
    public @Nullable Settings migrateConfiguration(@NonNull Settings settings) {
        return settings;
    }

    @Override
    public boolean validateConfiguration(@Nullable Settings configuration) {
        if(configuration == null) return false;

        if(configuration.locale() == null) {
            logger.error(AdventureUtility.plain("Your settings.yml is missing a defined locale."));
            logger.info(AdventureUtility.plain("You can regenerate your settings file by deleting it or defining the locale to use to resolve the issue."));

            return false;
        }

        return true;
    }

    @Override
    public void saveDefaultConfiguration() {
        plugin.saveResource("settings.yml", false);
    }
}