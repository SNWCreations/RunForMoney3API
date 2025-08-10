package snw.rfm.api.game.logic.out;

import snw.rfm.api.game.IGamePlayer;

public interface PlayerOutHandler {
    boolean respawn(IGamePlayer who, boolean broadcast);

    boolean queueOut(IGamePlayer who);

    boolean cancelPendingOut(IGamePlayer who);

    boolean isOutQueued(IGamePlayer who);

    long getBeforeAutoOutTicks(IGamePlayer who) throws IllegalStateException;

    boolean out(IGamePlayer who, boolean broadcast);

    boolean isOut(IGamePlayer who);
}
