package com.example.test.listeners;

import com.example.test.AirstrikeEffect;
import com.example.test.PowersPlugin;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.Tag;
import org.bukkit.inventory.ItemStack;

public class AirstrikeListener implements Listener {

    private final PowersPlugin plugin;

    public AirstrikeListener(PowersPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (!plugin.getAirstrikeManager().hasAirstrike(event.getPlayer()))
            return;
        if (event.getHand() != org.bukkit.inventory.EquipmentSlot.HAND)
            return;

        ItemStack item = event.getPlayer().getInventory().getItemInMainHand();
        if (!Tag.ITEMS_SWORDS.isTagged(item.getType()))
            return;

        Action action = event.getAction();
        if (action == Action.RIGHT_CLICK_BLOCK || action == Action.RIGHT_CLICK_AIR) {
            event.setCancelled(true);
            AirstrikeEffect.launch(plugin, event.getPlayer());
        }
    }
}
