package snw.rfm.api.abc;

import org.jetbrains.annotations.Nullable;

public record BlockPos(@Nullable ILevel level, IntVec3D position) {
    public Position toPosition() {
        return new Position(level, position.toVec3D());
    }
}
