package zen.mc;


import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Accept implements CommandExecutor {

@Override

public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
    boolean hereRequest = false;
    if (!(sender instanceof Player)) {
        sender.sendMessage("Only players can use this command!");
        return true;
    }

    String key = null;

    for (String z : Main.playerinfo.keySet()) {
        String a = Main.playerinfo.get(z);
        if (a.equalsIgnoreCase(sender.getName()) && z.equalsIgnoreCase(args[0])) { 
            key = z;
            break;
        }
    }

    if (key == null) {
        for (String x : Main.tpahereplayerinfo.keySet()) {
            String a = Main.tpahereplayerinfo.get(x);
            if (a.equalsIgnoreCase(sender.getName()) && x.equalsIgnoreCase(args[0])) {
                key = x;
                hereRequest = true;
                break;
            } else {
                continue;
            }
    }

        if (key == null) {
            sender.sendMessage("No TPA request found for you!");
            return true;
        }
    }

    if (hereRequest) {
        Player requester = Bukkit.getPlayer(key);
        Player target = Bukkit.getPlayer(Main.tpahereplayerinfo.get(key));

        if (requester == null || target == null) {
            sender.sendMessage("Player is not online anymore.");
            Main.tpahereplayerinfo.remove(key);
            return true;
        }

        target.teleport(requester.getLocation());
        requester.sendMessage("TPAhere request accepted! Teleporting now..");
        sender.sendMessage("You accepted the TPA request from " + requester.getName() + "!");
        Main.tpahereplayerinfo.remove(key);
        return true;

    } else {

        Player requester = Bukkit.getPlayer(key);
        Player target = Bukkit.getPlayer(Main.playerinfo.get(key));

        if (requester == null || target == null) {
            sender.sendMessage("Player is not online anymore.");
            Main.playerinfo.remove(key);
            return true;
        }

        requester.teleport(target.getLocation());
        requester.sendMessage("TPA request accepted! Teleporting now..");
        sender.sendMessage("You accepted the TPA request from " + requester.getName() + "!");
        Main.playerinfo.remove(key);

        return true;

    }  
}

    
}
