package me.duelboss;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import net.kyori.adventure.title.Title;
import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Registry;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.time.Duration;

final class U {
    static final String PREFIX = "§8[§c⚔ Duel§8] §7";
    private static final LegacyComponentSerializer LEG = LegacyComponentSerializer.legacySection();

    static Component c(String s) {
        return LEG.deserialize(s).decoration(TextDecoration.ITALIC, false);
    }

    static Particle particle(String key) {
        Particle p = null;
        try {
            p = Registry.PARTICLE_TYPE.get(NamespacedKey.minecraft(key));
        } catch (Exception ignored) {
        }
        return p == null ? Particle.CRIT : p;
    }

    static Sound sound(String key) {
        try {
            return Registry.SOUNDS.get(NamespacedKey.minecraft(key));
        } catch (Exception e) {
            return null;
        }
    }

    static void play(Location l, String key, float vol, float pitch) {
        Sound s = sound(key);
        if (s != null && l.getWorld() != null) l.getWorld().playSound(l, s, vol, pitch);
    }

    static void ping(Player p, String key, float pitch) {
        Sound s = sound(key);
        if (s != null) p.playSound(p.getLocation(), s, 1f, pitch);
    }

    static void fx(Location l, String key, int count, double spread, double speed) {
        try {
            l.getWorld().spawnParticle(particle(key), l, count, spread, spread, spread, speed);
        } catch (Exception ignored) {
        }
    }

    static void title(Player p, String t, String sub, int stayMs) {
        p.showTitle(Title.title(c(t), c(sub), Title.Times.times(
                Duration.ofMillis(200), Duration.ofMillis(stayMs), Duration.ofMillis(300))));
    }
}
