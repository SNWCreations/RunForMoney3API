package snw.rfm.api.game.variables;

import java.math.BigInteger;

public interface MoneySettings {
    BigInteger getMoneyPerSecond();

    void setMoneyPerSecond(BigInteger value);

    default void setMoneyPerSecond(long value) {
        setMoneyPerSecond(BigInteger.valueOf(value));
    }
}
