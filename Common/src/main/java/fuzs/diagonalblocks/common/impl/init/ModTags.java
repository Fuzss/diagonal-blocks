package fuzs.diagonalblocks.common.impl.init;

import fuzs.diagonalblocks.common.impl.DiagonalBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> NEVER_BLOCKS_DIAGONAL_CONNECTIONS_BLOCK_TAG = register(
                "never_blocks_diagonal_connections");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, DiagonalBlocks.id(name));
        }
    }
}
