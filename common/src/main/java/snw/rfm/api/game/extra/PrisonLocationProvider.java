package snw.rfm.api.game.extra;

import org.jetbrains.annotations.Nullable;
import snw.rfm.api.abc.Position;

public interface PrisonLocationProvider {
    @Nullable Position getPrisonLocation();

    void setPrisonLocation(@Nullable Position location);
}
