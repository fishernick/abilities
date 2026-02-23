package com.example.test;

import com.example.test.commands.PowerCommand;
import com.example.test.listeners.AirstrikeListener;
import com.example.test.listeners.ElectricityListener;
import com.example.test.listeners.StrengthListener;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

public class PowersPlugin extends JavaPlugin {

    private StrengthManager strengthManager;
    private ElectricityManager electricityManager;
    private AirstrikeManager airstrikeManager;

    @Override
    public void onEnable() {
        getLogger().info("Test plugin enabled!");

        strengthManager = new StrengthManager();
        electricityManager = new ElectricityManager(this);
        airstrikeManager = new AirstrikeManager();

        // Register commands

        getCommand("powers").setExecutor((sender, command, label, args) -> {
            if (sender instanceof Player player) {
                player.performCommand("zxm open skill_tree");
            } else {
                sender.sendMessage("This command can only be used by players.");
            }
            return true;
        });

        PowerCommand powerCommand = new PowerCommand(this);
        getCommand("power").setExecutor((sender, command, label, args) -> {
            powerCommand.handle(args);
            return true;
        });

        // need to add a listener to each power
        getServer().getPluginManager().registerEvents(new StrengthListener(this), this);
        getServer().getPluginManager().registerEvents(new ElectricityListener(this), this);
        getServer().getPluginManager().registerEvents(new AirstrikeListener(this), this);

        new ChargeDisplayTask(this).runTaskTimer(this, 0L, 10L);
    }

    @Override
    public void onDisable() {
        strengthManager.clear();
        getLogger().info("Test plugin disabled!");
    }

    public StrengthManager getStrengthManager() {
        return strengthManager;
    }

    public ElectricityManager getElectricityManager() {
        return electricityManager;
    }

    public AirstrikeManager getAirstrikeManager() {
        return airstrikeManager;
    }
}