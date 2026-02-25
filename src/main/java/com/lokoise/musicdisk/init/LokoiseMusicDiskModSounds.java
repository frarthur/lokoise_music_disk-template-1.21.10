/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.lokoise.musicdisk.init;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import com.lokoise.musicdisk.LokoiseMusicDiskMod;

public class LokoiseMusicDiskModSounds {
	public static SoundEvent JEMEGIVE;
	public static SoundEvent JAIMELECREEP;
	public static SoundEvent JFAISDESPELLESENDIAMS;
	public static SoundEvent JGEEKUNMAX;
	public static SoundEvent TOUSLESZOMBIES;
	public static SoundEvent SFRUNDEBITTOUTPOURRI;

	public static void load() {
		JEMEGIVE = register("jemegive", SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("lokoise_music_disk", "jemegive")));
		JAIMELECREEP = register("jaimelecreep", SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("lokoise_music_disk", "jaimelecreep")));
		JFAISDESPELLESENDIAMS = register("jfaisdespellesendiams", SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("lokoise_music_disk", "jfaisdespellesendiams")));
		JGEEKUNMAX = register("jgeekunmax", SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("lokoise_music_disk", "jgeekunmax")));
		TOUSLESZOMBIES = register("tousleszombies", SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("lokoise_music_disk", "tousleszombies")));
		SFRUNDEBITTOUTPOURRI = register("sfrundebittoutpourri", SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("lokoise_music_disk", "sfrundebittoutpourri")));
	}

	private static SoundEvent register(String registryname, SoundEvent element) {
		return Registry.register(BuiltInRegistries.SOUND_EVENT, ResourceLocation.fromNamespaceAndPath(LokoiseMusicDiskMod.MODID, registryname), element);
	}
}