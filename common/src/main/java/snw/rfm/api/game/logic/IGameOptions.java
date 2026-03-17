package snw.rfm.api.game.logic;

public interface IGameOptions {
    boolean isHunterFasterSprintEnabled();

    void setHunterFasterSprintEnabled(boolean value);

    boolean isCancelDamageIfNotHunt();

    void setCancelDamageIfNotHunt(boolean value);

    boolean isCancelOrZeroDamageAfterHunt(); // true -> cancel, false -> damage = 0

    void setCancelOrZeroDamageAfterHunt(boolean value);
}
