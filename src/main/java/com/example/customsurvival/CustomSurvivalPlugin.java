package com.example.customsurvival;

import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class CustomSurvivalPlugin extends JavaPlugin {
    private ChunkManager chunkManager;

    @Override
    public void onEnable() {
        chunkManager = new ChunkManager(this);
        chunkManager.load();

        ChunkCommands commands = new ChunkCommands(chunkManager);
        getCommand("chunkbuy").setExecutor(commands);
        getCommand("chunkmanage").setExecutor(commands);

        PluginManager pm = getServer().getPluginManager();
        pm.registerEvents(new ProtectionListener(chunkManager), this);
        pm.registerEvents(new GuiListener(), this);
        pm.registerEvents(new EnchantListener(), this);
        pm.registerEvents(new XpListener(), this);
        pm.registerEvents(new BowListener(), this);

        getServer().getScheduler().runTaskTimer(this, new DragonEggTask(), 20L, 20L);
    }

    @Override
    public void onDisable() {
        if (chunkManager != null) {
            chunkManager.save();
        }
    }
}
