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
package com.github.lukesky19.armorstandutils.locale;

import com.github.lukesky19.skylib.libs.configurate.objectmapping.ConfigSerializable;

import java.util.List;

/**
 * The plugin's locale messages.
 * @param version The config version.
 * @param prefix The plugin's prefix.
 * @param help A {@link List} of {@link String}s for the messages sent for the help command.
 * @param noArmorStandFound The message sent when no armor stand is found.
 * @param notAllowed The message sent when the player is not allowed to modify the armor stand.
 * @param toggledArms The message sent when the player toggles the armor stand's arms.
 * @param toggledPlate The message sent when the player toggles the armor stand's plate.
 */
@ConfigSerializable
public record Locale(
        int version,
        String prefix,
        List<String> help,
        String noArmorStandFound,
        String notAllowed,
        String toggledArms,
        String toggledPlate) {}