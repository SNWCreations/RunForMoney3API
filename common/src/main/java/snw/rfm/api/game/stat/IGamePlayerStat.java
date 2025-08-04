package snw.rfm.api.game.stat;

import org.jetbrains.annotations.NotNull;

import java.math.BigInteger;

public interface IGamePlayerStat {
    int getLivedSeconds();

    @NotNull BigInteger getEarnedMoney();
}
