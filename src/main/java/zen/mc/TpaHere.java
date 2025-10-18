package zen.mc;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpaHere implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        final Main instance =  Main.getPlugin(Main.class);
        if (sender instanceof Player) {
            if (sender.getName().equalsIgnoreCase(args[0])) {
                sender.sendMessage("You cannot tpa to yourself!");
                return false;
            } else if (Main.playerinfo.containsKey(sender.getName()) || Main.tpahereplayerinfo.containsKey(sender.getName())) {
                sender.sendMessage("You already have a pending teleport request!");
                return true;
            }

            String playername = sender.getName();
            String playertoreceive = Bukkit.getPlayer(args[0]).getName();
            if (playertoreceive != null) {
                sender.sendMessage("You have sent a teleport here request to: " + playertoreceive);
                Bukkit.getPlayer(args[0]).sendMessage(sender.getName() + " has sent a teleport here request to you. /tpaccept to accept, /tpdeny <username> to deny. This will expire in " + instance.getConfig().getString("tpa-timeout") + " seconds.");
                Main.tpahereplayerinfo.put(playername, playertoreceive);
                if (instance.getConfig().getBoolean("debug-mode")) { instance.getLogger().info("val: " + Main.tpahereplayerinfo.get(playername)); }

                instance.scheduler.runTaskLater(instance, () -> {
                    Main.tpahereplayerinfo.remove(playername, playertoreceive);
                    if (instance.getConfig().getBoolean("debug-mode")) { instance.getLogger().info("removed"); }
                }, 20L * instance.getConfig().getInt("tpa-timeout"));
            } else if (args[0] == null) {
                sender.sendMessage("You didn't specify anything");
            }
            return true;
        } else {
            return false;
        }
    }
    
}