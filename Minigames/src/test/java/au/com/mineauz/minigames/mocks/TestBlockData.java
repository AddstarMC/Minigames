package au.com.mineauz.minigames.mocks;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.SoundGroup;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.BlockSupport;
import org.bukkit.block.PistonMoveReaction;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.structure.Mirror;
import org.bukkit.block.structure.StructureRotation;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.VoxelShape;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Collections;

public class TestBlockData implements BlockData {
    @Override
    public @NotNull Material getMaterial() {
        return Material.CRIMSON_SIGN;
    }

    @Override
    public String getAsString() {
        return "";
    }

    @Override
    public String getAsString(boolean b) {
        return "SIGN";
    }

    @Override
    public @NotNull BlockData merge(BlockData blockData) {
        return this;
    }

    @Override
    public boolean matches(BlockData blockData) {
        return true;
    }

    @Override
    public @NotNull BlockData clone() {
        return this;
    }

    @Override
    public @NotNull SoundGroup getSoundGroup() {
        return null;
    }

    @Override
    public int getLightEmission() {
        return 0;
    }

    @Override
    public boolean isOccluding() {
        return false;
    }

    @Override
    public boolean requiresCorrectToolForDrops() {
        return false;
    }

    @Override
    public boolean isPreferredTool(@NotNull ItemStack tool) {
        return false;
    }

    @Override
    public @NotNull PistonMoveReaction getPistonMoveReaction() {
        return PistonMoveReaction.BREAK;
    }

    @Override
    public boolean isSupported(@NotNull Block block) {
        return false;
    }

    @Override
    public boolean isSupported(@NotNull Location location) {
        return false;
    }

    @Override
    public boolean isFaceSturdy(@NotNull BlockFace blockFace, @NotNull BlockSupport blockSupport) {
        return false;
    }

    @Override
    public VoxelShape getCollisionShape(org.bukkit.Location location) {
        return new VoxelShape() {
            @Override
            public Collection<BoundingBox> getBoundingBoxes() {
                return Collections.emptyList();
            }

            @Override
            public boolean overlaps(BoundingBox other) {
                return false;
            }
        };
    }

    @Override
    public org.bukkit.Color getMapColor() {
        return org.bukkit.Color.fromRGB(0, 0, 0);
    }

    @Override
    public @NotNull Material getPlacementMaterial() {
        return Material.CRIMSON_SIGN;
    }

    @Override
    public void rotate(@NotNull StructureRotation structureRotation) {

    }

    @Override
    public void mirror(@NotNull Mirror mirror) {

    }

    @Override
    public boolean isRandomlyTicked() {
        return false;
    }

    @Override
    public org.bukkit.block.BlockState createBlockState() {
        return null;
    }

    @Override
    public float getDestroySpeed(org.bukkit.inventory.ItemStack item, boolean allow) {
        return 1.0f;
    }

    @Override
    public void copyTo(org.bukkit.block.data.BlockData other) {
        // no-op for tests
    }
}
