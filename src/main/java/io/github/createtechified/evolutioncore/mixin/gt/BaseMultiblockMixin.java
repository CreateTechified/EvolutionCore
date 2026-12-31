package io.github.createtechified.evolutioncore.mixin.gt;

import brachy.modularui.api.drawable.Text;
import brachy.modularui.value.sync.BooleanSyncValue;
import brachy.modularui.value.sync.IntSyncValue;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.machine.MachineInstanceFactory;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.multiblock.Predicates;
import com.gregtechceu.gtceu.api.multiblock.pattern.MultiblockPatternBuilder;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.api.registry.registrate.builder.MultiblockMachineBuilder;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;
import com.gregtechceu.gtceu.common.data.GCYMBlocks;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.common.data.machines.GTMultiMachines;
import com.gregtechceu.gtceu.common.machine.multiblock.primitive.CokeOvenMachine;
import com.gregtechceu.gtceu.common.machine.multiblock.steam.SteamParallelMultiblockMachine;
import com.gregtechceu.gtceu.utils.lang.FormattingUtil;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.createtechified.evolutioncore.common.data.machine.electric.DistillationTowerMB;
import io.github.createtechified.evolutioncore.common.data.machine.electric.StandardElectricMB;
import io.github.createtechified.evolutioncore.common.data.utils.EvoPredicates;
import io.github.createtechified.evolutioncore.common.data.machine.electric.CoiledElectricMB;
import io.github.createtechified.evolutioncore.common.data.machine.primitive.PrimitiveBlastFurnace;
import io.github.createtechified.evolutioncore.common.registry.EvoBlocks;
import io.github.createtechified.evolutioncore.common.registry.recipes.EvoRecipeModifiers;
import io.github.createtechified.evolutioncore.common.registry.recipes.EvoRecipeTypes;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;

import java.util.Collections;
import java.util.function.Consumer;

import static com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection.*;
import static com.gregtechceu.gtceu.common.data.GTRecipeModifiers.*;
import static net.minecraft.world.level.block.state.properties.Half.*;

@Mixin(GTMultiMachines.class)
public class BaseMultiblockMixin {
    @Unique
    private static Consumer<MultiblockMachineBuilder<?>> evoc$pending;

    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=coke_oven")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<CokeOvenMachine> COKE_OVEN(GTRegistrate registrate, String name, MachineInstanceFactory<CokeOvenMachine> blockEntityFactory) {
        evoc$pending = b -> b.pattern(definition -> MultiblockPatternBuilder.start(FRONT, UP, RIGHT)
                .slice("XXX", "XXX", "BBB", "   ", "   ", "   ")
                .slice("XXX", "XXX", "XXX", "WXW", "WXW", "XUX")
                .slice("XXX", "X#X", "XXX", "XXX", "XXX", "LXR")
                .slice("XXX", "XYX", "XXX", "WXW", "WXW", "XDX")
                .where('Y', Predicates.controller(definition))
                .where('X', Predicates.blocks(GTBlocks.CASING_COKE_BRICKS.get()).and(Predicates.blocks(GTMachines.COKE_OVEN_HATCH.getBlock()).setMaxGlobalLimited(5)))
                .where('B', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), BACK, BOTTOM, true))
                .where('U', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), BACK, TOP, true))
                .where('L', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), LEFT, TOP, true))
                .where('R', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), RIGHT, TOP, true))
                .where('D', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), FRONT, TOP, true))
                .where('W', Predicates.blocks(EvoBlocks.CASING_COKE_BRICK_WALL.get())) // ^ | I have commit horrors that would disappoint my ancestors.
                .where('#', Predicates.air())
                .build());
        return registrate.multiblock(name, blockEntityFactory);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=primitive_blast_furnace")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<PrimitiveBlastFurnace> PRIMITIVE_BLAST_FURNACE(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        evoc$pending = b -> b.pattern(definition -> MultiblockPatternBuilder.start(FRONT, UP, RIGHT)
                .slice("BUUUB", "     ", "     ", "     ", "     ", "     ")
                .slice("LBBBR", " XIX ", " XXX ", " PXP ", " PXP ", " XIX ")
                .slice("LBBBR", " JXO ", " X&X ", " X#X ", " X#X ", " J#O ")
                .slice("LBBBR", " XKX ", " XYX ", " PXP ", " PXP ", " XKX ")
                .slice("BDDDB", "     ", "     ", "     ", "     ", "     ")
                .where('Y', Predicates.controller(definition))
                .where('X', Predicates.blocks(GTBlocks.CASING_PRIMITIVE_BRICKS.get()))
                .where('B', Predicates.blocks(GTBlocks.CASING_COKE_BRICKS.get()))
                .where('U', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), BACK, BOTTOM, true))
                .where('L', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), LEFT, BOTTOM, true))
                .where('R', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), RIGHT, BOTTOM, true))
                .where('D', EvoPredicates.directionalBlock(EvoBlocks.CASING_COKE_BRICK_STAIRS.get(), FRONT, BOTTOM, true))
                .where('I', EvoPredicates.directionalBlock(EvoBlocks.CASING_PRIMITIVE_BRICK_STAIRS.get(), BACK, TOP, true))
                .where('J', EvoPredicates.directionalBlock(EvoBlocks.CASING_PRIMITIVE_BRICK_STAIRS.get(), LEFT, TOP, true))
                .where('O', EvoPredicates.directionalBlock(EvoBlocks.CASING_PRIMITIVE_BRICK_STAIRS.get(), RIGHT, TOP, true))
                .where('K', EvoPredicates.directionalBlock(EvoBlocks.CASING_PRIMITIVE_BRICK_STAIRS.get(), FRONT, TOP, true))
                .where('P', Predicates.blocks(EvoBlocks.CASING_PRIMITIVE_BRICK_WALL.get()))
                .where('#', Predicates.air())
                .where('&', Predicates.air()
                        .or(Predicates.builder("SnowPredicate")
                                .predicate(ctx -> GTUtil.isBlockSnow(ctx.state()))
                                .toMultiPredicate()
                                .addTooltips(Component.literal("Can be snow"))))
                .build())
                .recipeType(EvoRecipeTypes.PRIMITIVE_BLAST_FURNACE);
        return registrate.multiblock(name, PrimitiveBlastFurnace::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=electric_blast_furnace")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<CoiledElectricMB> ELECTRIC_BLAST_FURNACE(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        evoc$pending = b -> b.pattern(definition -> MultiblockPatternBuilder.start(FRONT, UP, RIGHT)
                .slice("AXXXS", "ZCCCZ", "ZCCCZ", "ZCCCZ", "AIIIS")
                .slice("XXXXX", "CVCVC", "CVCVC", "CMBMC", "J O L")
                .slice("XXXXX", "CCCCC", "CCCCC", "CBBBC", "JOOOL")
                .slice("XXXXX", "CVCVC", "CVCVC", "CMBMC", "J O L")
                .slice("FXYXD", "ZCCCZ", "ZCCCZ", "ZCCCZ", "FKKKD")
                .where('Y', Predicates.controller(definition))
                .where('X', Predicates.blocks(GTBlocks.CASING_INVAR_HEATPROOF.get())
                        .and(Predicates.autoAbilities(definition.getRecipeTypes()))
                        .and(Predicates.autoAbilities(true, false, false)))
                .where('V', Predicates.blocks(GCYMBlocks.HEAT_VENT.get()))
                .where('Z', Predicates.blocks(EvoBlocks.CASING_INVAR_HEATPROOF_WALL.get()))
                .where('O', EvoPredicates.halfBlock(EvoBlocks.CASING_INVAR_HEATPROOF_SLAB.get(), BOTTOM))
                .where('C', Predicates.heatingCoils())
                .where('B', Predicates.frames(GTMaterials.Bronze))
                .where('M', Predicates.abilities(PartAbility.MUFFLER))
                .where('A', EvoPredicates.directionalBlock(EvoBlocks.CASING_INVAR_HEATPROOF_VERTICAL_STAIRS.get(), LEFT, false))
                .where('S', EvoPredicates.directionalBlock(EvoBlocks.CASING_INVAR_HEATPROOF_VERTICAL_STAIRS.get(), BACK, false))
                .where('D', EvoPredicates.directionalBlock(EvoBlocks.CASING_INVAR_HEATPROOF_VERTICAL_STAIRS.get(), RIGHT, false))
                .where('F', EvoPredicates.directionalBlock(EvoBlocks.CASING_INVAR_HEATPROOF_VERTICAL_STAIRS.get(), FRONT, false))
                .where('I', EvoPredicates.directionalBlock(EvoBlocks.CASING_INVAR_HEATPROOF_STAIRS.get(), FRONT, BOTTOM, true))
                .where('L', EvoPredicates.directionalBlock(EvoBlocks.CASING_INVAR_HEATPROOF_STAIRS.get(), LEFT, BOTTOM, true))
                .where('K', EvoPredicates.directionalBlock(EvoBlocks.CASING_INVAR_HEATPROOF_STAIRS.get(), BACK, BOTTOM, true))
                .where('J', EvoPredicates.directionalBlock(EvoBlocks.CASING_INVAR_HEATPROOF_STAIRS.get(), RIGHT, BOTTOM, true))
                .build())
                .recipeModifiers(EvoRecipeModifiers::ebfOverclock, BATCH_MODE)
                .additionalDisplay((controller, syncManager) -> {
                    if (!(controller instanceof CoiledElectricMB coilMachine))
                        return Collections.emptyList();
                    BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                            () -> new BooleanSyncValue(controller::isFormed));
                    IntSyncValue coilTemperature = syncManager.getOrCreateSyncHandler("coilTemperature", IntSyncValue.class,
                            () -> new IntSyncValue(() -> coilMachine.getCoilType().getCoilTemperature()));
                    IntSyncValue machineTier = syncManager.getOrCreateSyncHandler("machineTier", IntSyncValue.class,
                            () -> new IntSyncValue(() -> coilMachine.getTier()));

                    return Collections.singletonList(Text
                            .dynamic(() -> Component.translatable("gui.gtceu.machine.electric_blast_furnace.max_temp",
                                    Component.literal(
                                                    FormattingUtil.formatNumbers(coilTemperature.getIntValue() +
                                                            100L * Math.max(0, machineTier.getIntValue() - GTValues.MV)) + "K")
                                            .setStyle(Style.EMPTY.withColor(ChatFormatting.RED))))
                            .asWidget().setEnabledIf(w -> isFormed.getBoolValue()));
                });
        return registrate.multiblock(name, CoiledElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_chemical_reactor")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<CoiledElectricMB> LARGE_CHEMICAL_REACTOR(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        evoc$pending = b -> b.recipeModifiers(DEFAULT_ENVIRONMENT_REQUIREMENT, OC_PERFECT_SUBTICK, BATCH_MODE);
        return registrate.multiblock(name, CoiledElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=implosion_compressor")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> IMPLOSION_COMPRESSOR(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=pyrolyse_oven")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<CoiledElectricMB> PYROLYSE_OVEN(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        evoc$pending = b -> b.recipeModifiers(EvoRecipeModifiers::pyrolyseOvenOverclock, BATCH_MODE);
        return registrate.multiblock(name, CoiledElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=multi_smelter")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<CoiledElectricMB> MULTI_SMELTER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        evoc$pending = b -> b.recipeModifiers(EvoRecipeModifiers::multiSmelterParallel, BATCH_MODE);
        return registrate.multiblock(name, CoiledElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=cracker")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<CoiledElectricMB> CRACKER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        evoc$pending = b -> b.recipeModifiers(EvoRecipeModifiers::crackerOverclock, BATCH_MODE);
        return registrate.multiblock(name, CoiledElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=distillation_tower")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<DistillationTowerMB> DISTILLATION_TOWER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, DistillationTowerMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=vacuum_freezer")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> VACUUM_FREEZER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=steam_grinder")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<SteamParallelMultiblockMachine> STEAM_GRINDER(GTRegistrate registrate, String name, MachineInstanceFactory<SteamParallelMultiblockMachine> blockEntityFactory) {
        evoc$pending = b -> b.recipeType(GTRecipeTypes.DUMMY_RECIPES).renderMultiblockWorldPreview(false).renderMultiblockXEIPreview(false);
        return registrate.multiblock(name, blockEntityFactory);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=steam_oven")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<SteamParallelMultiblockMachine> STEAM_OVEN(GTRegistrate registrate, String name, MachineInstanceFactory<SteamParallelMultiblockMachine> blockEntityFactory) {
        evoc$pending = b -> b.recipeType(GTRecipeTypes.DUMMY_RECIPES).renderMultiblockWorldPreview(false).renderMultiblockXEIPreview(false);
        return registrate.multiblock(name, blockEntityFactory);
    }

    @WrapOperation(method = "<clinit>", remap = false, at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;register()Lcom/gregtechceu/gtceu/api/registry/registrate/entry/MachineEntry;"))
    private static MachineEntry<MultiblockMachineDefinition> evoc$applyPending(MultiblockMachineBuilder<?> builder, Operation<MachineEntry<MultiblockMachineDefinition>> original) {
        var p = evoc$pending;
        evoc$pending = null;
        if (p != null) p.accept(builder);
        return original.call(builder);
    }
}