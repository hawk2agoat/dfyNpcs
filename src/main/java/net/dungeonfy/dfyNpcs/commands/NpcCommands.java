package net.dungeonfy.dfyNpcs.commands;

import net.dungeonfy.dfyNpcs.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class NpcCommands implements CommandExecutor {
    private final Main plugin;
    private String prefix = Main.COMMAND_PREFIX;

    public NpcCommands(Main plugin) {
        this.plugin = plugin;
    }


    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player)) {return false;}

        if (args.length < 1) {
            sender.sendMessage("§cIncorrect syntax!!!");
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            if (args.length == 1) {
                plugin.getNpcManager().unloadAllNPCs();
                plugin.getNpcManager().loadNPCs();
                sender.sendMessage(prefix + "§aReloaded all npcs");
                return true;
            }
        }

        return false;
    }
}
