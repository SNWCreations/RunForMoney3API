package snw.rfm.api.abc;

import org.bukkit.Location;
import org.bukkit.NamespacedKey;
import org.bukkit.World;
import org.jetbrains.annotations.Nullable;

import static java.util.Objects.requireNonNull;

public final class BukkitABCs {
    private BukkitABCs() {
    }

    public static @Nullable ILevel fromBukkitOrNull(@Nullable World world) {
        return world == null ? null : new BukkitLevel(world);
    }
    
    public static @Nullable Position fromBukkitToPositionOrNull(@Nullable Location bukkit) {
        if (bukkit == null) {
            return null;
        }
        final ILevel level = fromBukkitOrNull(bukkit.getWorld());
        final double x = bukkit.getX();
        final double y = bukkit.getY();
        final double z = bukkit.getZ();
        final float yaw = bukkit.getYaw();
        final float pitch = bukkit.getPitch();
        final Vec3D pos = new Vec3D(x, y, z);
        return new Position(level, pos, yaw, pitch);
    }

    public static @Nullable BlockPos fromBukkitToBlockPosOrNull(@Nullable Location bukkit) {
        if (bukkit == null) {
            return null;
        }
        final ILevel level = fromBukkitOrNull(bukkit.getWorld());
        final int x = bukkit.getBlockX();
        final int y = bukkit.getBlockY();
        final int z = bukkit.getBlockZ();
        final IntVec3D pos = new IntVec3D(x, y, z);
        return new BlockPos(level, pos);
    }

    public static @Nullable World toBukkitOrNull(@Nullable ILevel level) {
        if (level instanceof BukkitLevel bukkit) {
            return bukkit.handle();
        } else {
            return null;
        }
    }

    public static @Nullable Location toBukkitOrNull(@Nullable Position abc) {
        if (abc != null) {
            final World world = toBukkitOrNull(abc.level());
            final Vec3D position = abc.position();
            final double x = position.x();
            final double y = position.y();
            final double z = position.z();
            return new Location(world, x, y, z);
        }
        return null;
    }

    public static @Nullable Location toBukkitOrNull(@Nullable BlockPos abc) {
        if (abc != null) {
            final World world = toBukkitOrNull(abc.level());
            final IntVec3D position = abc.position();
            final int x = position.x();
            final int y = position.y();
            final int z = position.z();
            return new Location(world, x, y, z);
        }
        return null;
    }

    public static @Nullable ILevel fromBukkitOrFail(@Nullable World world) {
        return world == null ? null : requireNonNull(fromBukkitOrNull(world), "Invalid level");
    }

    public static @Nullable Position fromBukkitToPositionOrFail(@Nullable Location bukkit) {
        return bukkit == null ? null : requireNonNull(fromBukkitToPositionOrNull(bukkit), "Invalid position");
    }

    public static @Nullable BlockPos fromBukkitToBlockPosOrFail(@Nullable Location bukkit) {
        return bukkit == null ? null : requireNonNull(fromBukkitToBlockPosOrNull(bukkit), "Invalid position");
    }

    public static @Nullable World toBukkitOrFail(@Nullable ILevel level) {
        return level == null ? null : requireNonNull(toBukkitOrNull(level), "Invalid level");
    }

    public static @Nullable Location toBukkitOrFail(@Nullable Position abc) {
        return abc == null ? null : requireNonNull(toBukkitOrNull(abc), "Invalid position");
    }

    public static @Nullable Location toBukkitOrFail(@Nullable BlockPos abc) {
        return abc == null ? null : requireNonNull(toBukkitOrNull(abc), "Invalid position");
    }

    public static NamespacedKey keyOrFail(String key) {
        return requireNonNull(NamespacedKey.fromString(key), "Invalid key");
    }
}
