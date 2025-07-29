package snw.rfm.api.game.extra;

import org.jetbrains.annotations.Nullable;
import snw.rfm.api.abc.BlockPos;

public interface AbandonBlockLocationProvider {
    @Nullable BlockPos getAbandonBlockLocation();

    void setAbandonBlockLocation(@Nullable BlockPos location);
}
