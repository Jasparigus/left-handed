package com.github.jasparigus.lefthanded;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;

@ConfigGroup(LeftHandedConfig.GROUP)
public interface LeftHandedConfig extends Config
{
	String GROUP = "left-handed";

	public enum LeftHandMode
	{
		OFF,
		ALWAYS,
		BOW_ONLY,
		EXCEPT_BOW
	}

	@ConfigItem(
		keyName = "mode",
		name = "Mode",
		description = "OFF: nothing. ALWAYS: mirror your character always." +
			"BOW_ONLY: mirror while a bow is wielded (true righty). " +
			"EXCEPT_BOW: mirror unless a bow is wielded (true lefty).",
		position = 0
	)
	default LeftHandMode mode()
	{
		return LeftHandMode.OFF;
	}

	@ConfigItem(
		keyName = "mirrorCrossbows",
		name = "Treat crossbows as bows",
		description = "Crossbows count as bows: in BOW_ONLY mode they trigger the mirror, in EXCEPT_BOW mode " +
			"they suppress it. OSRS crossbows are one-handed, so unchecking this (crossbows behave like any " +
			"other weapon) is reasonable if you prefer to think of them as trigger-hand weapons.",
		position = 1
	)
	default boolean mirrorCrossbows()
	{
		return true;
	}
}
