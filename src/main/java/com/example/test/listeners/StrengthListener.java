package com.example.test.listeners;

import com.example.test.PowersPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class StrengthListener implements Listener {

    private final PowersPlugin plugin;

    public StrengthListener(PowersPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerAttack(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) return;

        if (plugin.getStrengthManager().hasStrength(attacker)) {
            event.setDamage(event.getDamage() + 20.0); // 20 half-hearts = 10 full hearts
        }
    }
}
