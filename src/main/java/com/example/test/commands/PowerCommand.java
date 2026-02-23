package com.example.test.commands;

import com.example.test.PowersPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class PowerCommand {

    private final PowersPlugin plugin;

    public PowerCommand(PowersPlugin plugin) {
        this.plugin = plugin;
    }

    public void handle(String[] args) {
        switch (args[0].toLowerCase()) {
            case "str" -> handleStrength(args);
            case "ele" -> handleElectricity(args);
            case "airstrike" -> handleAirstrike(args);
        }
    }

    private void handleStrength(String[] args) {
        Player target;
        target = Bukkit.getPlayer(args[1]);

        if (plugin.getStrengthManager().hasStrength(target)) {
            plugin.getStrengthManager().removeStrength(target);
            target.sendMessage("§c§l⚔ Strength power removed!");
        } else {
            plugin.getStrengthManager().giveStrength(target);
            target.sendMessage("§a§l⚔ Strength power activated! §7(+10 hearts per hit)");
        }
    }

    private void handleElectricity(String[] args) {
        Player target;
        target = Bukkit.getPlayer(args[1]);

        if (plugin.getElectricityManager().hasElectricity(target)) {
            plugin.getElectricityManager().removeElectricity(target);
            target.sendMessage("§c§l⚡ Electricity power removed!");
        } else {
            plugin.getElectricityManager().giveElectricity(target);
            target.sendMessage("§a§l⚡ Electricity power activated! §7Sprint to build up static charge.");
            target.sendMessage("§7Charge adds up to §e+2.5 damage §7and pierces shields!");
        }
    }

    private void handleAirstrike(String[] args) {
        Player target;
        target = Bukkit.getPlayer(args[1]);

        if (plugin.getAirstrikeManager().hasAirstrike(target)) {
            plugin.getAirstrikeManager().removeAirstrike(target);
            target.sendMessage("§c§l Airstrike Power Removed");
        } else {
            plugin.getAirstrikeManager().giveAirstrike(target);
            target.sendMessage("§a§l Right click to fire an airstrike up to 75 blocks away (hold an item)");
        }
    }

}
