package com.example.test;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class StrengthManager {

    private final Set<UUID> activePlayers = new HashSet<>();

    public boolean hasStrength(org.bukkit.entity.Player player) {
        return activePlayers.contains(player.getUniqueId());
    }

    public void giveStrength(org.bukkit.entity.Player player) {
        activePlayers.add(player.getUniqueId());
    }

    public void removeStrength(org.bukkit.entity.Player player) {
        activePlayers.remove(player.getUniqueId());
    }

    public void clear() {
        activePlayers.clear();
    }
}
