package fuzs.diagonalblocks.common.api.v2.block;

import net.minecraft.util.CommonColors;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.BeaconBeamBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class DiagonalStainedGlassPaneBlock extends DiagonalGlassPaneBlock implements BeaconBeamBlock {
    private final int color;

    public DiagonalStainedGlassPaneBlock(BlockBehaviour.Properties properties, DyeColor color) {
        this(properties, CommonColors.TEXTURE_TINT_COLORS.pick(color));
    }

    public DiagonalStainedGlassPaneBlock(BlockBehaviour.Properties properties, int color) {
        super(properties);
        this.color = color;
    }

    @Override
    public int getColor() {
        return this.color;
    }
}
