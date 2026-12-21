package com.bloodwoodsoundthrottler;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class BloodwoodSoundThrottlerPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(BloodwoodSoundThrottlerPlugin.class);
		RuneLite.main(args);
	}
}