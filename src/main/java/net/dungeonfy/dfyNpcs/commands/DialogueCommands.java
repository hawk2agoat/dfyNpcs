package net.dungeonfy.dfyNpcs.commands;

import net.dungeonfy.dfyNpcs.Main;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class DialogueCommands implements CommandExecutor {

    private final Main plugin;
    private String prefix = Main.COMMAND_PREFIX;

    public DialogueCommands(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player)) {return false;}

        if (args.length < 1) {

        }
        if (args[0].equalsIgnoreCase("reload")) {
            if (args.length == 1) {
                plugin.getDialogueManager().loadDialogues();
                sender.sendMessage(prefix + "§aReloaded all dialogues");
                return true;
            }
        }

        return false;
    }
}