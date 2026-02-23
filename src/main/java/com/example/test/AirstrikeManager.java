package com.example.test;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class AirstrikeManager {

    private final Set<UUID> activePlayers = new HashSet<>();

    public boolean hasAirstrike(org.bukkit.entity.Player player) {
        return activePlayers.contains(player.getUniqueId());
    }

    public void giveAirstrike(org.bukkit.entity.Player player) {
        activePlayers.add(player.getUniqueId());
    }

    public void removeAirstrike(org.bukkit.entity.Player player) {
        activePlayers.remove(player.getUniqueId());
    }

    public void clear() {
        activePlayers.clear();
    }
}
