package com.example.test;

import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Objective;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class ElectricityManager {
    private final PowersPlugin plugin;
    private final Set<UUID> activePlayers = new HashSet<>();

    // Stores the distance_sprinted value at the time the ability was last used
    private final Map<UUID, Integer> lastDistance = new HashMap<>();

    public ElectricityManager(PowersPlugin plugin) {
        this.plugin = plugin;
    }

    public boolean hasElectricity(Player player) {
        return activePlayers.contains(player.getUniqueId());
    }

    public void giveElectricity(Player player) {
        activePlayers.add(player.getUniqueId());
        // Snapshot current sprint distance when power is first given
        lastDistance.put(player.getUniqueId(), getSprintDistance(player));
    }

    public void removeElectricity(Player player) {
        activePlayers.remove(player.getUniqueId());
        lastDistance.remove(player.getUniqueId());
    }

    /**
     * Returns the current charge level from 0 to 10.
     * Based on distance sprinted since the ability was activated (or last used).
     * Fully charges over the configured number of blocks (default 50).
     */
    public int getChargeLevel(Player player) {
        int blocksToFullCharge = plugin.getConfig().getInt("electricity.blocks-to-full-charge", 50);
        // Scoreboard tracks in centimetres (1 block = 100 units)
        int unitsToFullCharge = blocksToFullCharge * 100;

        int current = getSprintDistance(player);
        int last = lastDistance.getOrDefault(player.getUniqueId(), current);
        int delta = current - last;

        // Clamp between 0 and 10
        int level = (int) Math.min(10, (delta / (double) unitsToFullCharge) * 10);
        return Math.max(0, level);
    }

    /**
     * Call this when the player uses the ability, so charge resets from this point.
     */
    public void resetCharge(Player player) {
        lastDistance.put(player.getUniqueId(), getSprintDistance(player));
    }

    /**
     * Extra damage dealt: 0.25 * power level, capped at 2.5
     */
    public double getBonusDamage(Player player) {
        return Math.min(2.5, getChargeLevel(player) * 0.25);
    }

    private int getSprintDistance(Player player) {
        Scoreboard scoreboard = player.getServer().getScoreboardManager().getMainScoreboard();
        Objective objective = scoreboard.getObjective("distance_sprinted");
        if (objective == null) return 0;
        return objective.getScore(player.getName()).getScore();
    }

    public void clear() {
        activePlayers.clear();
        lastDistance.clear();
    }
}
