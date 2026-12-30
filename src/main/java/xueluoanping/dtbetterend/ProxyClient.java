package xueluoanping.dtbetterend;

import com.ferreusveritas.dynamictrees.api.client.ModelHelper;
import com.ferreusveritas.dynamictrees.blocks.BlockBranch;
import com.ferreusveritas.dynamictrees.blocks.BlockBranchCactus;
import com.ferreusveritas.dynamictrees.blocks.BlockBranchThick;
import com.ferreusveritas.dynamictrees.blocks.BlockDynamicLeaves;
import com.ferreusveritas.dynamictrees.blocks.BlockSurfaceRoot;
import com.ferreusveritas.dynamictrees.blocks.CapProperties;
import com.ferreusveritas.dynamictrees.blocks.LeavesPaging;
import com.ferreusveritas.dynamictrees.trees.Species;
import com.ferreusveritas.dynamictrees.trees.TreeFamily;
import xueluoanping.dtbetterend.family.BetterEndMushroomFamily;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyClient extends ProxyCommon {

	@Override
	public void init(FMLInitializationEvent event) {
		LeavesPaging.getLeavesMapForModId(DTBetterEnd.MODID).values().forEach(leaves ->
			ModelHelper.regColorHandler(leaves, (state, world, pos, tintIndex) ->
				((BlockDynamicLeaves) state.getBlock()).getProperties(state).foliageColorMultiplier(state, world, pos)
			)
		);
	}

	@Override
	public void registerModels() {
		for (TreeFamily family : ModTrees.families) {
			BlockBranch branch = family.getDynamicBranch();
			if (branch instanceof BlockBranchCactus) {
				ModelLoader.setCustomStateMapper(branch, new StateMap.Builder()
					.ignore(BlockBranchCactus.TRUNK, BlockBranchCactus.ORIGIN).build());
				ModelHelper.regModel(branch);
				continue;
			}

			ModelHelper.regModel(branch);

			ModelResourceLocation branchModel = new ModelResourceLocation(branch.getRegistryName(), "normal");
			ModelHelper.setGenericStateMapper(branch, branchModel);
			if (branch instanceof BlockBranchThick) {
				ModelHelper.setGenericStateMapper(((BlockBranchThick) branch).otherBlock, branchModel);
			}

			BlockSurfaceRoot roots = family.getSurfaceRoots();
			if (roots != null) {
				ModelLoader.setCustomStateMapper(roots, new StateMap.Builder().ignore(roots.getIgnorableProperties()).build());
			}

			// 动态菌盖方块也有物品形态（创造模式中键取到的就是它），需要像动态树自带的红/棕蘑菇盖那样
			// 注册物品模型，否则物品没有模型，拿在手里会显示为黑紫缺失材质。
			if (family instanceof BetterEndMushroomFamily) {
				CapProperties caps = ((BetterEndMushroomFamily) family).getCapProperties();
				ModelHelper.regModel(caps.getDynamicCapBlock());
				ModelHelper.regModel(caps.getDynamicCapCenterBlock());
			}
		}

		for (Species species : Species.REGISTRY) {
			if (species != null && ModTrees.families.contains(species.getFamily())) {
				ModelHelper.regModel(species.getSeed());
			}
		}
	}

}
