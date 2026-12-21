package com.bloodwoodsoundthrottler;

import com.google.inject.Provides;
import net.runelite.api.*;
import net.runelite.api.coords.WorldPoint;
import net.runelite.api.events.*;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;

import javax.inject.Inject;

/**
 * Collecting from Bloodwood trees (the AFK ones) spams a sound almost every
 * tick, which can be irritating, especially if you're one to use sound cues
 * to know when to start woodcutting again.
 *
 * This plugin throttles the sound outputted while collecting so only every Nth sound
 * will be played. One can still hear the collecting sounds, but not be annoyed/overwhelmed
 * by them.
 */

@PluginDescriptor(
		name = "Bloodwood Sound Throttler",
		description = "Throttles the collect sound while collecting sap from a Bloodwood tree.",
		tags = {"woodcutting", "blood", "bloodwood", "tree", "sound"}
)
public class BloodwoodSoundThrottlerPlugin extends Plugin
{
	private static final int BLOODWOOD_TREE_COLLECT_SOUND_ID = 1794;
	private static final int BLOODWOOD_REGION_ID = 10874;

	@Inject
	private Client client;

	@Inject
	private BloodwoodSoundThrottlerConfig config;

	private int soundCount = 0;

	@Provides
	BloodwoodSoundThrottlerConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(BloodwoodSoundThrottlerConfig.class);
	}

	@Override
	protected void shutDown()
	{
		soundCount = 0;
	}

	@Subscribe
	public void onGameTick(GameTick tick)
	{
		// reset count when not interacting with tree
		// this makes the sound play immediately when
		// they reinteract with the tree
		Player player = client.getLocalPlayer();
		if (player == null)
			return;

		if (player.getAnimation() == -1)
			soundCount = 0;
	}

	@Subscribe
	public void onSoundEffectPlayed(SoundEffectPlayed event)
	{
		if (event.getSoundId() != BLOODWOOD_TREE_COLLECT_SOUND_ID || !isInBloodwoodRegion())
			return;

		// throttle sound to play once for every
		// N times it's found.
		if (soundCount != 0)
			event.consume();

		soundCount++;
		soundCount = soundCount % config.playEveryNth();
	}

	private boolean isInBloodwoodRegion()
	{
		Player player = client.getLocalPlayer();
		if (player == null)
		{
			return false;
		}

		WorldPoint location = WorldPoint.fromLocalInstance(client, player.getLocalLocation());
		return location != null && location.getRegionID() == BLOODWOOD_REGION_ID;
	}
}