package snw.rfm.api.game.options;

import org.jetbrains.annotations.Nullable;
import snw.rfm.api.game.IGamePlayer;

/**
 * The class for describing player-specific game options. <br>
 * These options are expected to be un-related to in-game stuff,
 *  for options that affects in-game behaviour for a player,
 *  get {@link IGamePlayerInGameOptions} via {@link IGameOptions#getPlayerInGameOptions(IGamePlayer)} instead.
 */
public interface IGamePlayerGlobalOptions {
    /**
     * Return true if this player have cape enabled, false otherwise. <br>
     * When {@code null} is returned by this method, we will use result from {@link IGameOptions#setCapeEnabled(boolean)} instead. <br>
     * In other words, the result of this method will override {@link IGameOptions#isCapeEnabled()} result if this method returns non-null value.
     *
     * @return See above
     */
    @Nullable Boolean isCapeEnabled();

    /**
     * Set the cape availability for this player.
     *
     * @param value Cape availability of this player, use {@code null} to follow default
     * @see #isCapeEnabled()
     */
    void setCapeEnabled(@Nullable Boolean value);
}
