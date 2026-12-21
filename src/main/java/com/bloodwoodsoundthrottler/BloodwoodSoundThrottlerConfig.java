package com.bloodwoodsoundthrottler;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Range;

@ConfigGroup(BloodwoodSoundThrottlerConfig.GROUP)
public interface BloodwoodSoundThrottlerConfig extends Config
{
	String GROUP = "bloodwoodsoundthrottler";

	@Range(min = 1, max = 10)
	@ConfigItem(
			keyName = "playEveryNth",
			name = "Play every Nth sound",
			description = "The bigger the value, the less you'll be spammed with the collecting sound."
	)
	default int playEveryNth()
	{
		return 4;
	}
}