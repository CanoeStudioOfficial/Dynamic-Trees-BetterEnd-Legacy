package xueluoanping.dtbetterend.mushroom;

import com.ferreusveritas.dynamictrees.blocks.BlockDynamicCap;
import com.ferreusveritas.dynamictrees.blocks.CapProperties;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Random;

/**
 * 不会自动塌落的菌盖方块，对应 1.21 版 Better End 附属里的 {@code StableDynamicCapBlock}。
 * Better End 的菌盖形状（尤其是下垂的伞沿）并不总是与中心或上一环相邻，若走 Dynamic Trees 原版的
 * DISTANCE 支撑链检查，整片菌盖会在邻居更新时被逐块销毁，所以这里把更新检查关掉。
 */
public class StableDynamicCapBlock extends BlockDynamicCap {

	public StableDynamicCapBlock(CapProperties properties, String name) {
		super(properties, name);
	}

	@Override
	public void neighborChanged(IBlockState state, World world, BlockPos pos, Block blockIn, BlockPos fromPos) {
	}

	@Override
	public void updateTick(World world, BlockPos pos, IBlockState state, Random rand) {
	}

}
