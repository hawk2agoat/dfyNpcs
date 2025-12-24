package net.dungeonfy.dfyNpcs;

import net.dungeonfy.dfyNpcs.commands.DialogueCommands;
import net.dungeonfy.dfyNpcs.commands.NpcCommands;
import net.dungeonfy.dfyNpcs.listeners.NpcInteractEvent;
import net.dungeonfy.dfyNpcs.npcs.utils.DialogueManager;
import net.dungeonfy.dfyNpcs.npcs.utils.NpcManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.logging.Logger;

public final class Main extends JavaPlugin {

    public Logger logger = getLogger();
    private DialogueManager dm;
    private NpcManager nm;

    public static String COMMAND_PREFIX = "§8[§6Dfy§bNpcs§8] ";

    @Override
    public void onEnable(){
        // Plugin startup logic
        saveDefaultConfig();
        createDataFolders();

        saveDefaultFile("npcs/example_npc.yml");
        saveDefaultFile("dialogues/example_dialogue.yml");
        saveDefaultFile("trades/example_trade.yml");
        saveDefaultFile("quests/example_quest.yml");

        this.dm = new DialogueManager(this);
        dm.loadDialogues();

        this.nm = new NpcManager(this);
        nm.loadNPCs();

        getCommand("npc").setExecutor(new NpcCommands(this));
        getCommand("dialogue").setExecutor(new DialogueCommands(this));

        getServer().getPluginManager().registerEvents(new NpcInteractEvent(), this);

        logger.info("Hallo o/ (from staddr). Everything should be loaded!");

    }

    private void createDataFolders(){
        File dataFolder = getDataFolder();

        if (!(dataFolder.exists())){
            dataFolder.mkdirs();
        }

        String[] subFolders = {"npcs", "quests", "trades", "dialogues"};

        for (String sub : subFolders){
            File folder = new File(dataFolder, sub);

            if (!(folder.exists())){
                folder.mkdirs();
                logger.info("Created folder " + folder.getPath() + "!");
            }
        }
    }

    private void saveDefaultFile(String path) {
        File outFile = new File(getDataFolder(), path);
        saveResource(path, true);
        logger.info("Loaded path: " + path);
    }

    @Override
    public void onDisable(){
        // Plugin shutdown logic
        nm.unloadAllNPCs();
    }

    public DialogueManager getDialogueManager(){
        return dm;
    }
    public NpcManager getNpcManager(){
        return nm;
    }
}
