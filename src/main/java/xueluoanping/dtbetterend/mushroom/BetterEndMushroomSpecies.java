package xueluoanping.dtbetterend.mushroom;

import com.ferreusveritas.dynamictrees.systems.mushroomlogic.MushroomShape;
import com.ferreusveritas.dynamictrees.trees.SpeciesMushroom;
import com.ferreusveritas.dynamictrees.util.SafeChunkBounds;
import com.ferreusveritas.dynamictrees.worldgen.JoCode;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import xueluoanping.dtbetterend.family.BetterEndMushroomFamily;

import java.util.List;
import java.util.Random;

/**
 * Better End 巨型蘑菇物种基类：使用 Dynamic Trees 的动态菌盖系统，但保留 1.12 原有的生长逻辑、
 * 土壤与 jo code 树形。
 */
public abstract class BetterEndMushroomSpecies extends SpeciesMushroom {

	protected BetterEndMushroomSpecies(ResourceLocation name, BetterEndMushroomFamily family, MushroomShape shape) {
		super(name, family, family.getCapProperties(), false, false);
		setMushroomShape(shape);
	}

	@Override
	public boolean isThick() {
		return true;
	}

	@Override
	public boolean isTransformable() {
		return false;
	}

	@Override
	public boolean getRequiresTileEntity(World world, BlockPos pos) {
		return false;
	}

	// 巨型蘑菇没有动态树叶，保持 1.12 原有的“不腐烂”行为，也避免触发树叶相关的强转
	@Override
	public boolean handleRot(World world, List<BlockPos> ends, BlockPos rootPos, BlockPos treePos, int soilLife, SafeChunkBounds safeBounds) {
		return false;
	}

	@Override
	public boolean rot(World world, BlockPos pos, int neighborCount, int radius, Random random, boolean rapid) {
		return false;
	}

	// 世界生成仍然沿用 1.12 的 jo code 树形，菌盖由 FeatureGenBetterEndDynamicCap 在生成后铺设，
	// 而不是让每根枝干末端各撑起一个小菌盖
	@Override
	public JoCode getJoCode(String joCodeString) {
		return new JoCode(joCodeString);
	}

}
