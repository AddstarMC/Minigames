package au.com.mineauz.minigames.objects;

import be.seeseemelk.mockbukkit.UnimplementedOperationException;
import be.seeseemelk.mockbukkit.block.state.BlockStateMock;
import net.kyori.adventure.text.Component;
import org.bukkit.DyeColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Sign;
import org.bukkit.block.sign.Side;
import org.bukkit.block.sign.SignSide;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class MockSign extends BlockStateMock implements Sign {
    private final LinkedList<String> lines = new LinkedList<>();
    private boolean edittable;

    public MockSign(Material material, boolean edittable) {
        super(material);

        this.edittable = edittable;
        lines.add("");
        lines.addLast("");
        lines.addLast("");
        lines.addLast("");
    }

    @Override
    public @NotNull List<Component> lines() {
        ArrayList<Component> out = new ArrayList<>(this.lines.size());
        for (String s : this.lines) {
            out.add(Component.text(s));
        }
        return Collections.unmodifiableList(out);
    }

    @Override
    public @NotNull Component line(int i) throws IndexOutOfBoundsException {
        return Component.text(getLine(i));
    }

    @Override
    public void line(int i, @NotNull Component component) throws IndexOutOfBoundsException {
        setLine(i, component.toString());
    }

    @Override
    public String[] getLines() {
        String[] out = new String[lines.size()];
        return lines.toArray(out);
    }

    @Override
    public @NotNull String getLine(int i) throws IndexOutOfBoundsException {
        return lines.get(i);
    }


    @Override
    public void setLine(int i, @NotNull String s) throws IndexOutOfBoundsException {
        lines.set(i, s);
    }

    @Override
    public boolean isEditable() {
        return edittable;
    }

    @Override
    public void setEditable(boolean b) {
        edittable = b;
    }

    @Override
    public boolean isWaxed() {
        return false;
    }

    @Override
    public void setWaxed(boolean b) {

    }

    @Override
    public boolean isGlowingText() {
        return false;
    }

    @Override
    public void setGlowingText(boolean b) {

    }

    @Override
    public Location getLocation(Location loc) {
        return super.getLocation(loc);
    }

    @Override
    public boolean isCollidable() {
        return false;
    }

    @Override
    public @Unmodifiable Collection<ItemStack> getDrops() {
        return Collections.emptyList();
    }

    @Override
    public @Unmodifiable Collection<ItemStack> getDrops(@Nullable ItemStack tool) {
        return Collections.emptyList();
    }

    @Override
    public @Unmodifiable Collection<ItemStack> getDrops(@NotNull ItemStack tool, @Nullable Entity entity) {
        return Collections.emptyList();
    }

    @Override
  public @NotNull PersistentDataContainer getPersistentDataContainer() {
    throw new UnimplementedOperationException("This is not yet implemented");
  }

    @Override
    public boolean isSnapshot() {
        return false;
    }

    @Override
    public @Nullable DyeColor getColor() {
        return null;
    }

    @Override
    public void setColor(DyeColor color) {

    }

    @Override
    public @NotNull SignSide getSide(@NotNull Side side) {
        return new SimpleSignSide(this);
    }

    private static class SimpleSignSide implements SignSide {
        private final MockSign parent;

        SimpleSignSide(MockSign parent) {
            this.parent = parent;
        }

        @Override
        public @NotNull List<Component> lines() {
            ArrayList<Component> out = new ArrayList<>(parent.lines.size());
            for (String s : parent.lines) {
                out.add(Component.text(s));
            }
            return Collections.unmodifiableList(out);
        }

        @Override
        public @NotNull String[] getLines() {
            return parent.getLines();
        }

        @Override
        public @NotNull Component line(int index) {
            return Component.text(parent.getLine(index));
        }

        @Override
        public void line(int index, @NotNull Component component) {
            parent.setLine(index, component.toString());
        }

        @Override
        public boolean isGlowingText() {
            return parent.isGlowingText();
        }

        @Override
        public void setGlowingText(boolean glowing) {
            parent.setGlowingText(glowing);
        }

        @Override
        public @Nullable DyeColor getColor() {
            return parent.getColor();
        }

        @Override
        public void setColor(DyeColor color) {
            parent.setColor(color);
        }

        // Backwards-compatible helpers if API requires string-based access
        @Override
        public @NotNull String getLine(int index) {
            return parent.getLine(index);
        }

        @Override
        public void setLine(int index, @NotNull String line) {
            parent.setLine(index, line);
        }
    }
}
