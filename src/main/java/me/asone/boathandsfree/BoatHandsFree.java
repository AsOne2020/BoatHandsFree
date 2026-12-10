/*
 * This file is part of the BoatHandsFree project, licensed under the
 * GNU Lesser General Public License v3.0
 *
 * Copyright (C) 2025  As_One and contributors
 *
 * BoatHandsFree is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * BoatHandsFree is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with BoatHandsFree.  If not, see <https://www.gnu.org/licenses/>.
 */


package me.asone.boathandsfree;

//? if fabric {
import net.fabricmc.api.ModInitializer;
//?} elif forge {
/*import net.minecraftforge.fml.common.Mod;
*///?} elif neoforge {
/*import net.neoforged.fml.common.Mod;
*///?}

//? if forgelike {
/*@Mod(BoatHandsFree.MOD_ID)
*///?}
public class BoatHandsFree
		//? if fabric {
		implements ModInitializer
		//?}
{
	public static final String MOD_ID = "boathandsfree";

	//? if fabric {
	@Override
	public void onInitialize() {
	}
	//?} elif forgelike {
	/*public BoatHandsFree() {
	}
	*///?}
}
