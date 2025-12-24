package net.dungeonfy.dfyNpcs.npcs.types;

import net.dungeonfy.dfyNpcs.Main;
import net.dungeonfy.dfyNpcs.npcs.utils.DialogueManager;
import net.dungeonfy.dfyNpcs.npcs.utils.DialogueType;
import net.dungeonfy.dfyNpcs.npcs.utils.NpcType;
import net.md_5.bungee.api.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class DialogueNpc extends NPC {
    private final DialogueManager dm;
    private final String dialogueID;

    public DialogueNpc(Main plugin, String name, Location loc, EntityType entype, String id, String dialogueID) {
        super(plugin, name, loc, entype, id);
        this.dm = plugin.getDialogueManager();
        this.dialogueID = dialogueID;
        this.type = NpcType.DIALOGUE;
    }

    private static String parsePlaceholders(Player p, String line){
        return line
                .replace("<player>", p.getName())
                .replace("<location>", p.getLocation().toString());
    }

    @Override
    public void onInteract(Player p) {
        if(!dm.exists(dialogueID)){
            p.sendMessage("§a" + name + " §7I have nothing to say to you...");
            return;
        }

        List<String> lines = dm.getLines(dialogueID);
        DialogueType type = dm.getType(dialogueID);
        double interval = dm.getInterval(dialogueID);

        if (type == DialogueType.RANDOM) {
            String line = lines.get(ThreadLocalRandom.current().nextInt(lines.size()));
            p.sendMessage("§a"+name+"§7 "+line);
        } else {
            new BukkitRunnable() {
                int index = 0;
                @Override
                public void run() {
                    if (index >= lines.size()){
                        cancel();
                        return;
                    }
                    String raw = lines.get(index);
                    String msg = parsePlaceholders(p, raw);
                    p.sendMessage("§a" + name + "§7 " + msg);
                    index++;
                }
            }.runTaskTimer(plugin, 0L, (long) (interval * 20));
        }
    }
}
