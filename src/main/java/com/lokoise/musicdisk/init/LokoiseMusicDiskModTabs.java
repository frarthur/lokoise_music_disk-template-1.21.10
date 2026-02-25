/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.lokoise.musicdisk.init;

import net.minecraft.world.item.CreativeModeTabs;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public class LokoiseMusicDiskModTabs {
	public static void load() {
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(tabData -> {
			tabData.accept(LokoiseMusicDiskModItems.JEMEGIVE);
			tabData.accept(LokoiseMusicDiskModItems.JAIMELECREEP);
			tabData.accept(LokoiseMusicDiskModItems.SFRUNDEBITTOUTPOURRI);
			tabData.accept(LokoiseMusicDiskModItems.TOUSLESZOMBIES);
			tabData.accept(LokoiseMusicDiskModItems.JFAISDESPELLESENDIAMS);
			tabData.accept(LokoiseMusicDiskModItems.JGEEKUNMAX);
		});
	}
}