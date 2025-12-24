package net.dungeonfy.dfyNpcs.npcs.utils;

import net.dungeonfy.dfyNpcs.Main;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DialogueManager {
    private final Main plugin;
    //    it goes        id : (type : value) everything in () is data
    private static final Map<String, Map<String, Object>> dialogues = new HashMap<>();

    public DialogueManager(Main plugin) {
        this.plugin = plugin;
    }

    public void loadDialogues() {
        dialogues.clear();

        File folder = new File(plugin.getDataFolder(), "dialogues");
        if (!folder.exists()) folder.mkdirs();
        File[] files = folder.listFiles(((dir, name) -> name.endsWith(".yml")));
        if (files == null) return;

        for (File file : files) {
            try {
                YamlConfiguration config = YamlConfiguration.loadConfiguration(file);
                parseDialogue(config);
            } catch (Exception e) {
                plugin.logger.severe("Unable to load dialogue from " + file.getPath());
            }
        }
        plugin.logger.info("Loaded " + dialogues.size() + " dialogues.");

    }

    public void parseDialogue(YamlConfiguration config) {
        for (String key : config.getKeys(false)) {
            ConfigurationSection section = config.getConfigurationSection(key);
            if (section == null) continue;

            Map<String, Object> data = new HashMap<>();
            data.put("interval", section.getDouble("interval", 1));
            data.put("type", section.getString("type", "ordered"));
            data.put("lines", section.getStringList("lines"));

            dialogues.put(key, data);
        }
    }

    public boolean exists(String id) {
        return dialogues.containsKey(id);
    }

    public List<String> getLines(String id){
        Map<String, Object> d = dialogues.get(id);
        if (d==null) return Collections.emptyList();
        return (List<String>) d.get("lines");
    }

    public double getInterval(String id) {
        Map<String, Object> d = dialogues.get(id);
        if (d==null) return 1;
        return (double) d.getOrDefault("interval", 1);
    }

    public DialogueType getType(String id) {
        Map<String, Object> d = dialogues.get(id);
        if (d==null) return DialogueType.ORDERED;
        String tStr = (String) d.getOrDefault("type", "ordered");
        try {
            return DialogueType.fromString(tStr);
        } catch (IllegalArgumentException e){
            plugin.logger.warning("Cant resolve dialogue type!");
            return DialogueType.ORDERED;
        }
    }

    public static Map<String, Map<String, Object>> getDialogues(){
        return dialogues;
    }

}
