package snw.rfm.api.game.options;

import snw.rfm.api.game.IGamePlayer;

/**
 * The class for configuring some in-game behaviour.
 */
public interface IGameOptions {
    boolean isHunterFasterSprintEnabled();

    void setHunterFasterSprintEnabled(boolean value);

    boolean isCancelDamageIfNotHunt();

    void setCancelDamageIfNotHunt(boolean value);

    boolean isCancelOrZeroDamageAfterHunt(); // true -> cancel, false -> damage = 0

    void setCancelOrZeroDamageAfterHunt(boolean value);

    /**
     * Return the default value for deciding player's cape availability when {@link IGamePlayerGlobalOptions#isCapeEnabled()} returns {@code null}.
     *
     * @return See above
     */
    boolean isCapeEnabled();

    /**
     * Set the default value for deciding player's cape availability when {@link IGamePlayerGlobalOptions#isCapeEnabled()} returns {@code null}.
     *
     * @param value See above
     */
    void setCapeEnabled(boolean value);

    IGamePlayerInGameOptions getPlayerInGameOptions(IGamePlayer who);
}
