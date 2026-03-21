package snw.rfm.api;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import snw.rfm.api.game.IBukkitGamePlayer;

import java.util.UUID;

public interface IRFMBukkitPlugin extends IRFMPlugin, Plugin {
    @Override
    IBukkitGamePlayer getGamePlayer(UUID uuid);

    IBukkitGamePlayer getGamePlayer(Player player);
}
