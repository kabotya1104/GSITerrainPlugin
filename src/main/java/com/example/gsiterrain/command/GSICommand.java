package com.example.gsiterrain.command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import com.example.gsiterrain.GSITerrainPlugin;
import com.example.gsiterrain.gui.TerrainGUI;
import com.example.gsiterrain.task.GenerationTask;

public class GSICommand implements CommandExecutor {
    private GSITerrainPlugin plugin;

    public GSICommand(GSITerrainPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("gsi.admin")) {
            sender.sendMessage(prefix() + "§cYou don't have permission to use this command.");
            return true;
        }

        if (!(sender instanceof Player)) {
            sender.sendMessage(prefix() + "§cThis command can only be run by a player.");
            return true;
        }

        Player player = (Player) sender;

        if (args.length == 0) {
            sendHelp(player);
            return true;
        }

        String subcommand = args[0].toLowerCase();

        switch (subcommand) {
            case "gui":
                handleGUI(player);
                break;
            case "generate":
                handleGenerate(player, args);
                break;
            case "preview":
                player.sendMessage(prefix() + "§ePreview not yet implemented.");
                break;
            case "cancel":
                handleCancel(player);
                break;
            case "reload":
                handleReload(player);
                break;
            case "info":
                handleInfo(player);
                break;
            default:
                sendHelp(player);
        }

        return true;
    }

    private void handleGUI(Player player) {
        TerrainGUI gui = new TerrainGUI(player, plugin);
        gui.open();
        player.sendMessage(prefix() + "§aOpened terrain configuration GUI.");
    }

    private void handleGenerate(Player player, String[] args) {
        GenerationTask task = new GenerationTask(player, plugin);
        
        if (args.length >= 3) {
            try {
                int width = Integer.parseInt(args[1]);
                int length = Integer.parseInt(args[2]);
                task.setGenerationArea(width, length);
            } catch (NumberFormatException e) {
                player.sendMessage(prefix() + "§cInvalid dimensions. Usage: /gsi generate [width] [length]");
                return;
            }
        }

        plugin.getTaskManager().addTask(task);
        player.sendMessage(prefix() + "§aGeneration started!");
    }

    private void handleCancel(Player player) {
        plugin.getTaskManager().cancelForPlayer(player);
        player.sendMessage(prefix() + "§aGeneration cancelled.");
    }

    private void handleReload(Player player) {
        plugin.getPluginConfig().reload();
        player.sendMessage(prefix() + "§aConfiguration reloaded!");
    }

    private void handleInfo(Player player) {
        player.sendMessage(prefix() + "§6GSI Terrain Plugin v1.0.0");
        player.sendMessage("§eRequired: Paper 1.21.8, Java 21");
        player.sendMessage("§eCredited: Geospatial Information Authority of Japan (GSI)");
        player.sendMessage("§eSource: https://cyberjapandata.gsi.go.jp/");
        player.sendMessage("§eUse /gsi gui to start.");
    }

    private void sendHelp(Player player) {
        player.sendMessage(prefix() + "§6GSI Terrain Plugin Help");
        player.sendMessage("§e/gsi gui §7- Open configuration GUI");
        player.sendMessage("§e/gsi generate [width] [length] §7- Start generation");
        player.sendMessage("§e/gsi preview §7- Preview terrain");
        player.sendMessage("§e/gsi cancel §7- Cancel current generation");
        player.sendMessage("§e/gsi reload §7- Reload configuration");
        player.sendMessage("§e/gsi info §7- Show plugin information");
    }

    private String prefix() {
        return "§6[GSI]§r ";
    }
}
