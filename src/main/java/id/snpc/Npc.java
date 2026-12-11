package id.snpc;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;

import java.util.ArrayList;
import java.util.List;

public class Npc {

    public final int id;
    public String world = "";
    public double x, y, z;
    public float yaw, pitch;

    public String title = "&6&lNPC";
    public String subtitle = "";
    public String skin = "";
    public String tpWorld = "";
    public String countWorld = "";
    public List<String> commands = new ArrayList<>();

    public Npc(int id) {
        this.id = id;
    }

    public void setLocation(Location l) {
        world = l.getWorld().getName();
        x = l.getX();
        y = l.getY();
        z = l.getZ();
        yaw = l.getYaw();
        pitch = l.getPitch();
    }

    public Location location() {
        World w = Bukkit.getWorld(world);
        return w == null ? null : new Location(w, x, y, z, yaw, pitch);
    }

    public void save(ConfigurationSection s) {
        s.set("world", world);
        s.set("x", x);
        s.set("y", y);
        s.set("z", z);
        s.set("yaw", (double) yaw);
        s.set("pitch", (double) pitch);
        s.set("title", title);
        s.set("subtitle", subtitle);
        s.set("skin", skin);
        s.set("tp-world", tpWorld);
        s.set("count-world", countWorld);
        s.set("commands", commands);
    }

    public static Npc load(int id, ConfigurationSection s) {
        Npc n = new Npc(id);
        n.world = s.getString("world", "");
        n.x = s.getDouble("x");
        n.y = s.getDouble("y");
        n.z = s.getDouble("z");
        n.yaw = (float) s.getDouble("yaw");
        n.pitch = (float) s.getDouble("pitch");
        n.title = s.getString("title", n.title);
        n.subtitle = s.getString("subtitle", "");
        n.skin = s.getString("skin", "");
        n.tpWorld = s.getString("tp-world", "");
        n.countWorld = s.getString("count-world", "");
        n.commands = new ArrayList<>(s.getStringList("commands"));
        return n;
    }
}
