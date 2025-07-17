package snw.rfm.api.game.extra;

import org.bukkit.Location;
import org.jetbrains.annotations.Nullable;

public interface BukkitPrisonLocationProvider extends PrisonLocationProvider {
    @Nullable Location getPrisonLocationInternal();

    void setPrisonLocationInternal(@Nullable Location location);
}
