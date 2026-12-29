# Dynamic Trees for Better End (1.12.2)

为 **Better End Forge 1.12.2** 添加 Dynamic Trees 动态树木支持的附属模组。
内容对照 1.21 / 26.1.2 版 `DynamicTrees-BetterEnd` 进行了补充与同步。

- 依赖：`dynamictrees` 0.13.6、`retrofuturecore`、`betterendforge` 1.1.1
- 构建：`./gradlew build`，产物位于 `build/libs/dtbetterend-1.0.0.jar`

## 物种

### 原有物种（已按 26.1.2 配置更新）

| 物种 | 生长逻辑 | 土壤 | 完美群系 |
|---|---|---|---|
| dragon_tree | DragonTreeLogic | shadow_grass | shadow_forest |
| lacugrove | LacugroveLogic | end_moss | megalake_grove |
| lucernia | LucerniaLogic | rutiscus | lantern_woods |
| pythadendron | PythadendronLogic | chorus_nylium | chorus_forest |
| tenanea | DarkOakLogic（原版深色橡木） | pink_moss | blossoming_spires |

更新内容：生长参数、寿命、最大枝干半径、完美群系、土壤，以及生成特性（`BaseTrunkClearance`、`FeatureGenRoots`、`TreeSafeMound`、升级版 `FeatureGenFlowerVines`、`RemoveBrokenChorus`）。

### 新增物种

| 物种 | 类型 | 说明 |
|---|---|---|
| helix_tree（螺旋树） | 粗干树 | `HelixTreeLogic` 双螺旋生长，conifer 树叶，amber_moss 土壤 |
| dragon_helix_tree（龙螺旋树） | dragon_tree 家族第二物种 | `DragonHelixTreeLogic`，完美群系 waterfall_ponds，复用 lucernia 树叶与外层叶 |
| umbrella_tree（伞树） | 粗干树 | `UmbrellaTreeLogic` 主干生长，生成特性用 `umbrella_tree_membrane` 搭建伞状穹顶并悬挂 `umbrella_tree_cluster` |
| neon_cactus（霓虹仙人掌） | 仙人掌 | `BlockBranchCactus` + `NeonCactusLogic`，土壤 moss_or_dust，完美群系 neon_oasis |
| amaranita（阿玛拉尼塔菇） | 巨型蘑菇 | `MushroomStemLogic(18,2)`，剖面菌盖（幼年圆顶、成年宽平） + 菌褶/灯笼/绒毛装饰 |
| jellyshroom（果冻菇） | 巨型蘑菇 | `MushroomStemLogic(12,3)`，剖面菌盖（宽浅伞面、边缘下垂） |
| mossy_glowshroom（苔藓荧光菇） | 巨型蘑菇 | `MushroomStemLogic(15,2)`，剖面菌盖（深喇叭形） + 菌褶/绒毛装饰 |

## 生长逻辑

- `DragonTreeLogic`、`LacugroveTreeLogic`、`LucerniaTreeLogic`、`PythadendronTreeLogic`：按 26.1.2 方向权重重写
- `HelixTreeLogic`、`DragonHelixTreeLogic`、`UmbrellaTreeLogic`、`MushroomStemLogic`、`NeonCactusLogic`：新增
- tenanea 改用 Dynamic Trees 自带的 `DarkOakLogic`

## 生成特性

- `BaseTrunkClearanceGenFeature`：世界生成时清理树干基部，并把树干半径与上方枝干对齐
- `TreeSafeMoundGenFeature`：周围已有树结构时不堆土丘
- `FeatureGenFlowerVines`：顶生花藤（filalux / tenanea_flowers），数量 4、最长 6、带末端方块、非世界生成 0.75 概率
- `RemoveBrokenChorusGenFeature`：清理被树破坏的紫颂连通块
- `BetterEndDecorationsGenFeature`：蘑菇菌褶、灯笼、绒毛装饰（贴着动态菌盖下方生成）
- 蘑菇世界生成沿用 `SpeciesMushroom` 的 `JoCodeMushroom`：`NodeMushroomInflator` 在 jo code 各末端按高度推算菌盖年龄并逐片铺设
- `UmbrellaTreeCanopyGenFeature` / `UmbrellaTreeClustersGenFeature`：伞树穹顶与果实簇

## 土壤

新增 `amber_moss`、`end_moss`、`foggy_soil`、`jungle_moss`、`sangnum`，原有 `moss_or_dust`、`shadow_grass`、`rutiscus`、`pink_moss`、`chorus_nylium` 保留。

## 世界生成

`assets/dtbetterend/worldgen/default.json` 按 26.1.2 补全 11 个 BetterEnd 群系的物种与密度配置，包括多物种权重混合（umbrella_jungle 的 umbrella_tree + jellyshroom）。

## 其它

- `ModFeatureCanceller`：取消 BetterEnd 原生对应的树、蘑菇、仙人掌特征，避免重复生成
- `ModEvents`：清除外层叶与蘑菇绒毛的掉落物
- 资源：新增种子贴图与模型、粗树干/根/树苗/菌盖的 blockstate 与模型、12 个 `jo_codes`、中英文语言条目

## 1.12.2 简化说明

- 巨型蘑菇改用 Dynamic Trees 的动态菌盖系统（`CapProperties` + 剖面形状 Kit `dtbetterend:amaranita` / `jellyshroom` / `mossy_glowshroom`，参数与 26.1.2 一致），菌盖会随生长信号扩张，砍断树干时整片菌盖一起塌落并参与掉落
- 菌盖方块为 `dtbetterend:*_cap` / `*_cap_center`（贴图取 Better End 原生菌盖），使用不自动塌落的 `StableDynamicCapBlock`；精准采集掉落 `betterendforge` 的原生菌盖方块，中键取到菌盖方块自身，徒手破坏按 1:1 概率掉落小蘑菇
- 伞树同样使用真实的 `umbrella_tree_membrane` / `umbrella_tree_cluster` 方块，而不是特殊动态树叶状态
- 为编译动态菌盖 API，`gradle/scripts/dependencies.gradle` 改用 `libs/dynamictrees-0.13.6-dev.jar`（CurseForge 上的 0.13.6 不含菌盖类）
