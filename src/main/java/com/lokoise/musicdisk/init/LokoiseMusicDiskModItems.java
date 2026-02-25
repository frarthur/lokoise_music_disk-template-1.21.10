/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.lokoise.musicdisk.init;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import com.lokoise.musicdisk.item.*;
import com.lokoise.musicdisk.LokoiseMusicDiskMod;

import java.util.function.Function;

public class LokoiseMusicDiskModItems {
	public static Item JEMEGIVE;
	public static Item JAIMELECREEP;
	public static Item SFRUNDEBITTOUTPOURRI;
	public static Item TOUSLESZOMBIES;
	public static Item JFAISDESPELLESENDIAMS;
	public static Item JGEEKUNMAX;

	public static void load() {
		JEMEGIVE = register("jemegive", JemegiveItem::new);
		JAIMELECREEP = register("jaimelecreep", JaimelecreepItem::new);
		SFRUNDEBITTOUTPOURRI = register("sfrundebittoutpourri", SfrundebittoutpourriItem::new);
		TOUSLESZOMBIES = register("tousleszombies", ToutleszombiesItem::new);
		JFAISDESPELLESENDIAMS = register("jfaisdespellesendiams", JfaisdespellesendiamsItem::new);
		JGEEKUNMAX = register("jgeekunmax", JgeekunmaxItem::new);
	}

	// Start of user code block custom items
	// End of user code block custom items
	@SuppressWarnings("unchecked")
	private static <I extends Item> I register(String name, Function<Item.Properties, ? extends I> supplier) {
		return (I) Items.registerItem(ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(LokoiseMusicDiskMod.MODID, name)), (Function<Item.Properties, Item>) supplier);
	}
}