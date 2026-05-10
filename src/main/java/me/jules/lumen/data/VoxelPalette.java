package me.jules.lumen.data;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import java.util.ArrayList;
import java.util.List;

public class VoxelPalette {
    private final List<BlockState> states = new ArrayList<>();
    public VoxelPalette() {
        // Only add air if we can safely access it, otherwise handle it in generation
        try {
            states.add(Blocks.AIR.getDefaultState());
        } catch (Exception ignored) {}
    }
    public int getOrAdd(BlockState state) {
        int index = states.indexOf(state);
        if (index == -1) {
            index = states.size();
            states.add(state);
        }
        return index;
    }
    public int size() { return states.size(); }
}
