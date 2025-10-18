package zen.mc;

import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.Command;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitScheduler;

import java.util.HashMap;


public class Main extends JavaPlugin {
    BukkitScheduler scheduler = Bukkit.getScheduler();
    public static HashMap<String, String> playerinfo = new HashMap<String, String>();
    public static HashMap<String, String> tpahereplayerinfo = new HashMap<String, String>();

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player && args.length > 0) {
            if (sender.getName().equalsIgnoreCase(args[0])) {
                sender.sendMessage("You cannot tpa to yourself!");
                return true;
            } else if (Main.playerinfo.containsKey(sender.getName()) || Main.tpahereplayerinfo.containsKey(sender.getName())) {
                sender.sendMessage("You already have a pending teleport request!");
                return true;
            }
            String playername = sender.getName();
            String playertoreceive = Bukkit.getPlayer(args[0]).getName();
            if (playertoreceive != null) {
                sender.sendMessage("You have sent a teleport request to: " + playertoreceive);
                Bukkit.getPlayer(args[0]).sendMessage(sender.getName() + " has sent a teleport request to you. /tpaccept to accept, /tpdeny <username> to deny.  This will expire in " + getConfig().getString("tpa-timeout") + " seconds.");
                playerinfo.put(playername, playertoreceive);
                if (getConfig().getBoolean("debug-mode")) { getLogger().info("val: " + playerinfo.get(playername)); }

                scheduler.runTaskLater(this, () -> {
                    playerinfo.remove(playername, playertoreceive);
                    if (getConfig().getBoolean("debug-mode")) { getLogger().info("removed"); }
                }, 20L * getConfig().getInt("tpa-timeout"));
            } else if (args.length > 0) {
                sender.sendMessage("You didn't specify anything");
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void onEnable() {
   
        // command
        this.getCommand("tpa").setExecutor(this);
        this.getCommand("tpaccept").setExecutor(new Accept());
        this.getCommand("tpahere").setExecutor(new TpaHere());
        this.getCommand("tpdeny").setExecutor(new Deny());

        // init
        saveDefaultConfig();
        getLogger().info("Enabled SimpleTPAPlugin!");
    }

    @Override
    public void onDisable() {
        // cleanup
        playerinfo.clear();
        tpahereplayerinfo.clear();
        
        getLogger().info("Disabling SimpleTPAPlugin!");
    }
}