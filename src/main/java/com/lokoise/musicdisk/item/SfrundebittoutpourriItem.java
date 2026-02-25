package com.lokoise.musicdisk.item;

import net.minecraft.world.item.Item;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import com.lokoise.musicdisk.LokoiseMusicDiskMod;

public class SfrundebittoutpourriItem extends Item {
	public SfrundebittoutpourriItem(Item.Properties properties) {
		super(properties.stacksTo(1).jukeboxPlayable(ResourceKey.create(Registries.JUKEBOX_SONG, ResourceLocation.fromNamespaceAndPath(LokoiseMusicDiskMod.MODID, "sfrundebittoutpourri"))));
	}
}