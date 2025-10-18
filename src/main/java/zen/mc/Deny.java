package zen.mc;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Deny implements CommandExecutor {
    final Main instance = Main.getPlugin(Main.class);

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        boolean c = false;
        String key = null;

        if (sender instanceof Player) {
            if (args.length == 0) { sender.sendMessage("You didn't specify anything!"); return false;}
            for (String a : Main.playerinfo.keySet()) {
                String b = Main.playerinfo.get(a);
                if (b.equalsIgnoreCase(sender.getName()) && a.equalsIgnoreCase(args[0])) {
                    Bukkit.getPlayer(a).sendMessage("The player " + b + " has denied your teleport request!");
                    sender.sendMessage("You have denied " + a + "'s teleport request!");
                    Main.playerinfo.remove(a);
                    key = a;
                    c = true;
                    break;
                } else {
                    continue;
                }
            }

            if (!c) {
                for (String d : Main.tpahereplayerinfo.keySet()) {
                    String e = Main.tpahereplayerinfo.get(d);
                    if (e.equalsIgnoreCase(sender.getName())) {
                        Bukkit.getPlayer(d).sendMessage("The player " + e + " has denied your teleport here request!");
                        sender.sendMessage("You have denied " + d + "'s teleport here request!");
                        Main.playerinfo.remove(d);
                        key = d;
                        c = true;
                        break;
                    }
                }


            }

            if (!c) {
                sender.sendMessage("You have no teleport requests!");
            } else {
                Player requester = Bukkit.getPlayer(key);
                Player target = Bukkit.getPlayer(Main.tpahereplayerinfo.get(key));
                if (requester == null || target == null) {
                    sender.sendMessage("Player is not online anymore.");
                    Main.tpahereplayerinfo.remove(key);
                    return true;
                }
            }

            return true;
        } else {
            return false;
        }
    }
}
