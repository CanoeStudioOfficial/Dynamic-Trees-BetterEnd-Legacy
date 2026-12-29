package xueluoanping.dtbetterend.blocks;

import com.ferreusveritas.dynamictrees.blocks.BlockBranchMushroom;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;
import java.util.Map;

/**
 * 巨型蘑菇树干：继承 Dynamatic Trees 的蘑菇树干，因此菌盖会随生长信号扩张、砍伐时整片菌盖一起塌落；
 * 同时复用 {@link BetterEndDecorationCleaner} 清理菌褶 / 灯笼 / 绒毛等 Better End 装饰方块。
 */
public class BetterEndBlockBranchMushroom extends BlockBranchMushroom {

	public BetterEndBlockBranchMushroom(Material material, String name) {
		this(material, name, false);
		BetterEndBlockBranchMushroom other = new BetterEndBlockBranchMushroom(material, name + "x", true);
		this.otherBlock = other;
		other.otherBlock = this;
		this.cacheBranchThickStates();
	}

	protected BetterEndBlockBranchMushroom(Material material, String name, boolean extended) {
		super(material, name, extended);
	}

	@Override
	protected void destroyLeaves(World world, BlockPos cutPos, Species species, List<BlockPos> endPoints, Map<BlockPos, IBlockState> destroyedLeaves, List<BlockItemStack> drops) {
		super.destroyLeaves(world, cutPos, species, endPoints, destroyedLeaves, drops);
		BetterEndDecorationCleaner.clean(world, cutPos, species, endPoints, drops);
	}

}
