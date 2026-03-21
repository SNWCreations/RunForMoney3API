package snw.rfm.api;

import org.jetbrains.annotations.Nullable;
import snw.rfm.api.abc.ObjectResolver;
import snw.rfm.api.game.IGamePlayer;
import snw.rfm.api.game.launch.GameLauncher;
import snw.rfm.api.game.options.IGamePlayerGlobalOptions;

import java.util.UUID;

public interface IRFMPlugin {
    boolean isDisabling();

    IGamePlayer getGamePlayer(UUID uuid);

    @Nullable // null is returned if audience not found
    String getTranslationEntry(UUID audience, String key);

    ObjectResolver getObjectResolver();

    GameLauncher getGameLauncher();

    /**
     * Get {@link IGamePlayerGlobalOptions} instance bound to a player.
     *
     * @param who The options instance holder
     * @return The options instance
     * @throws IllegalArgumentException Thrown if given player is not in
     * @apiNote Implementations does not guarantee the {@link IGamePlayerGlobalOptions} instance creation timing.
     */
    IGamePlayerGlobalOptions getPlayerGlobalOptions(IGamePlayer who) throws IllegalArgumentException;
}
