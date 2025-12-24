package net.dungeonfy.dfyNpcs.npcs.utils;

import net.dungeonfy.dfyNpcs.Main;
import net.dungeonfy.dfyNpcs.npcs.types.DialogueNpc;
import net.dungeonfy.dfyNpcs.npcs.types.NPC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.EntityType;

import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class NpcManager {

    private static Main plugin;

    private static Map<String, NPC> npcMap = new HashMap<>();

    public NpcManager(Main plugin) {
        this.plugin = plugin;
    }

    public NPC getNpc(String id){
        return npcMap.get(id);
    }

    public static Map<String, NPC> getNpcMap(){
        return npcMap;
    }

    public void loadNPCs(){
        npcMap.clear();

        File folder = new File(plugin.getDataFolder(), "npcs");
        if (!folder.exists()){folder.mkdirs();}
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".yml"));
        if (files == null) {return;}

        for(File file : files){
            YamlConfiguration config = YamlConfiguration.loadConfiguration(file);
            parseNPC(config);
        }
    }

    public void parseNPC(YamlConfiguration config) {

        for (String id : config.getKeys(false)) {
            ConfigurationSection section = config.getConfigurationSection(id);
            if (section == null) {continue;}

            try {
                String name = section.getString("name");
                EntityType entype = EntityType.valueOf((section.getString("entity")).toUpperCase());
                NpcType type = NpcType.fromString(section.getString("type"));
                World world = Bukkit.getWorld(section.getString("location.world"));
                double x = section.getDouble("location.x");
                double y = section.getDouble("location.y");
                double z = section.getDouble("location.z");
                float pitch = (float) section.getDouble("location.pitch");
                float yaw = (float) section.getDouble("location.yaw");
                if (world == null) {continue;}

                Location loc = new Location(world, x, y, z, yaw, pitch);

                NPC npc = createNPCFromType(id, name, entype, loc, type, section);

                if (npc != null){
                    npcMap.put(id, npc);
                    npc.spawn();
                }

            }catch (Exception e){
                plugin.logger.severe("Failed to load Npc from " + id + ">> " +  e.getMessage());
            }
        }
    }

    private NPC createNPCFromType(String id, String name, EntityType entype, Location loc, NpcType type, ConfigurationSection section){
        switch (type){
            case DIALOGUE:
                String dialogueID = section.getString("dialogueID");
                return new DialogueNpc(plugin, name, loc, entype, id, dialogueID);
            default: return null;
        }
    }

    public void unloadNPC(String id) {
        NPC npc = npcMap.get(id);

        if (npc != null && npc.getEntity() != null && !npc.getEntity().isDead()) {
            npcMap.remove(id);
            npc.getEntity().remove();
            plugin.logger.info("Removed npc " + id + " successfully!");
        } else if (npc.getEntity().isDead()) {
            npcMap.remove(id);
            plugin.logger.info("Npc " + id + " was already dead, removing anyways.");
        }else {
            plugin.logger.info("Npc " + id + " could not be found or does not exist.");
        }
    }

    public void unloadAllNPCs() {
        Set<String> keys = new HashSet<>(npcMap.keySet());
        for (String id : keys) {
            unloadNPC(id);
        }
        plugin.logger.info("Unloaded all Npcs!");
    }

}
