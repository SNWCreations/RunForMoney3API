package snw.rfm.api.abc;

public record IntVec3D(int x, int y, int z) {
    public Vec3D toVec3D() {
        return new Vec3D(x, y, z);
    }
}
