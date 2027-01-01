package com.example.godmode;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public final class GodModePlugin extends JavaPlugin {

    private static final String TAG = "godmode";
    private static final int AMPLIFIER = 3; // level 4 effects
    private static final int DURATION_TICKS = 220; // 11s, reapplied every 10s

    @Override
    public void onEnable() {
        // Toggle command
        getCommand("godmode").setExecutor((sender, cmd, label, args) -> {
            if (!(sender instanceof Player player)) {
                sender.sendMessage("Players only.");
                return true;
            }
            if (!player.hasPermission("godmode.toggle")) {
                player.sendMessage("No permission.");
                return true;
            }
            if (player.getScoreboardTags().contains(TAG)) {
                player.removeScoreboardTag(TAG);
                player.sendMessage("God mode disabled.");
            } else {
                player.addScoreboardTag(TAG);
                player.sendMessage("God mode enabled.");
            }
            return true;
        });

        // Reapply effects every 10 seconds (200 ticks)
        Bukkit.getScheduler().runTaskTimer(this, this::applyEffects, 1L, 200L);
        getLogger().info("GodMode enabled.");
    }

    private void applyEffects() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (!player.getScoreboardTags().contains(TAG)) continue;
            apply(player, PotionEffectType.STRENGTH);              // Strength
            apply(player, PotionEffectType.RESISTANCE);          // Resistance
            apply(player, PotionEffectType.REGENERATION);         // Regeneration
            apply(player, PotionEffectType.SPEED);                // Speed
            apply(player, PotionEffectType.JUMP_BOOST);               // Jump Boost
        }
    }

    private void apply(Player player, PotionEffectType type) {
        // (ambient, particles, icon) - no particles to avoid screen clutter
        player.addPotionEffect(new PotionEffect(type, DURATION_TICKS, AMPLIFIER, false, false, false));
    }

    @Override
    public void onDisable() {
        getLogger().info("GodMode disabled.");
    }
}
