package snw.rfm.api.game.logic;

public interface IGameOptions {
    boolean isHunterFasterSprintEnabled();

    void setHunterFasterSprintEnabled(boolean value);

    boolean isCancelDamageIfNotHunt();

    void setCancelDamageIfNotHunt(boolean value);
}
