package com.example.test;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class ChargeDisplayTask extends BukkitRunnable {

    private final PowersPlugin plugin;

    public ChargeDisplayTask(PowersPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {
        for (Player player : plugin.getServer().getOnlinePlayers()) {
            if (!plugin.getElectricityManager().hasElectricity(player)) continue;

            int charge = plugin.getElectricityManager().getChargeLevel(player);
            double bonus = plugin.getElectricityManager().getBonusDamage(player);

            String bar = buildBar(charge);

            // Show in action bar so it doesn't clutter chat
            player.sendActionBar(Component.text(
                "§e⚡ Static Charge: " + bar + " §7[" + charge + "/10] §f(+" + String.format("%.2f", bonus) + " dmg)"
            ));
        }
    }

    private String buildBar(int charge) {
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            if (i < charge) {
                bar.append("§e█"); // filled
            } else {
                bar.append("§8█"); // empty
            }
        }
        return bar.toString();
    }
}
