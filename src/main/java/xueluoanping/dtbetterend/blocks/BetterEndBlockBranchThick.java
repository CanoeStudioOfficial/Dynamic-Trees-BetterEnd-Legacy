package xueluoanping.dtbetterend.blocks;

import com.ferreusveritas.dynamictrees.blocks.BlockBranchThick;
import com.ferreusveritas.dynamictrees.trees.Species;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.List;
import java.util.Map;

/**
 * Thick branch that also removes the Better End decoration blocks (umbrella tree canopy, outer leaves)
 * when the dynamic tree is felled.
 */
public class BetterEndBlockBranchThick extends BlockBranchThick {

	public BetterEndBlockBranchThick(Material material, String name) {
		super(material, name);
		// Replace the default pair block with our subclass so that felling through either half is handled.
		BetterEndBlockBranchThick other = new BetterEndBlockBranchThick(material, name + "x", true);
		this.otherBlock = other;
		other.otherBlock = this;
		this.cacheBranchThickStates();
	}

	protected BetterEndBlockBranchThick(Material material, String name, boolean extended) {
		super(material, name, extended);
	}

	@Override
	protected void destroyLeaves(World world, BlockPos cutPos, Species species, List<BlockPos> endPoints, Map<BlockPos, IBlockState> destroyedLeaves, List<BlockItemStack> drops) {
		super.destroyLeaves(world, cutPos, species, endPoints, destroyedLeaves, drops);
		BetterEndDecorationCleaner.clean(world, cutPos, species, endPoints, drops);
	}

}
