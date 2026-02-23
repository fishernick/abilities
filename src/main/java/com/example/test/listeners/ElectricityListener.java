package com.example.test.listeners;

import com.example.test.PowersPlugin;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

public class ElectricityListener implements Listener {

    private final PowersPlugin plugin;

    public ElectricityListener(PowersPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerAttack(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player attacker)) return;
        if (!plugin.getElectricityManager().hasElectricity(attacker)) return;

        int charge = plugin.getElectricityManager().getChargeLevel(attacker);
        if (charge == 0) return;

        double bonus = plugin.getElectricityManager().getBonusDamage(attacker);

        // Apply the bonus damage on top of existing damage
        event.setDamage(event.getDamage() + bonus);

        // Shield piercing: if target is a player blocking with a shield, deal bonus damage directly
        if (event.getEntity() instanceof Player target) {
            ItemStack offhand = target.getInventory().getItemInOffHand();
            if (offhand.getType() == Material.SHIELD && target.isBlocking()) {
                // Deal the bonus damage directly, bypassing the shield reduction
                target.damage(bonus, attacker);
            }
        }

        // Reset charge after use so the player has to re-sprint to charge again
        plugin.getElectricityManager().resetCharge(attacker);
    }
}
