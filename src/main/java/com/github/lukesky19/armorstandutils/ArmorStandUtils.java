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
package com.github.lukesky19.armorstandutils;

import com.github.lukesky19.armorstandutils.command.ArmorStandCommand;
import com.github.lukesky19.armorstandutils.integration.HookManager;
import com.github.lukesky19.armorstandutils.locale.LocaleManager;
import com.github.lukesky19.armorstandutils.settings.SettingsManager;
import com.github.lukesky19.skylib.common.api.adventure.AdventureUtility;
import com.github.lukesky19.skylib.paper.api.plugin.SkyPlugin;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.PluginManager;

/**
 * The plugin's main class.
 */
public final class ArmorStandUtils extends SkyPlugin {
    private SettingsManager settingsManager;
    private LocaleManager localeManager;

    /**
     * Constructor
     */
    public ArmorStandUtils() {}

    /**
     * The method ran when the plugin is enabled.
     */
    @Override
    public void onEnable() {
        if(!checkSkyLibVersion()) return;

        settingsManager = new SettingsManager(this);
        localeManager = new LocaleManager(this, settingsManager);
        HookManager hookManager = new HookManager(this);

        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS,
                commands -> commands.registrar()
                        .register(new ArmorStandCommand(localeManager, hookManager).createCommand(),
                                "Command to manage armor stands."));
    }

    @Override
    public void reload() {
        settingsManager.loadConfiguration();
        localeManager.loadConfiguration();
    }

    /**
     * Checks if the Server has the proper SkyLib version.
     * @return true if it does, false if not.
     */
    private boolean checkSkyLibVersion() {
        PluginManager pluginManager = this.getServer().getPluginManager();
        Plugin skyLib = pluginManager.getPlugin("SkyLib");
        if(skyLib != null && skyLib.isEnabled()) {
            String version = skyLib.getPluginMeta().getVersion();
            String[] splitVersion = version.split("\\.");
            int first = Integer.parseInt(splitVersion[0]);

            if(first >= 2) {
                return true;
            }
        }

        this.getComponentLogger().error(AdventureUtility.plain("SkyLib Version 2.0.0.0 or newer is required to run this plugin."));
        this.getServer().getPluginManager().disablePlugin(this);
        return false;
    }
}