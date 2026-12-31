package io.github.createtechified.evolutioncore.mixin.gt;

import brachy.modularui.api.drawable.Text;
import brachy.modularui.value.sync.BooleanSyncValue;
import brachy.modularui.value.sync.IntSyncValue;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.machine.MachineInstanceFactory;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.api.registry.registrate.builder.MultiblockMachineBuilder;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.machines.GCYMMachines;
import com.gregtechceu.gtceu.common.machine.trait.LatheRecipeLogic;
import com.gregtechceu.gtceu.utils.lang.FormattingUtil;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.createtechified.evolutioncore.common.data.machine.electric.CoiledElectricMB;
import io.github.createtechified.evolutioncore.common.data.machine.electric.DistillationTowerMB;
import io.github.createtechified.evolutioncore.common.data.machine.electric.GCYMMacerationTowerMB;
import io.github.createtechified.evolutioncore.common.data.machine.electric.StandardElectricMB;
import io.github.createtechified.evolutioncore.common.data.utils.EvoMachineInstanceFactories;
import io.github.createtechified.evolutioncore.common.registry.recipes.EvoRecipeModifiers;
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

@Mixin(GCYMMachines.class)
public class GCYMMultiblockMixin {
    @Unique
    private static Consumer<MultiblockMachineBuilder<?>> evoc$pending;

    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_maceration_tower")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<GCYMMacerationTowerMB> LARGE_MACERATION_TOWER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, GCYMMacerationTowerMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_chemical_bath")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_CHEMICAL_BATH(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, EvoMachineInstanceFactories.GCYM_CHEMICAL_BATH);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_centrifuge")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_CENTRIFUGE(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_mixer")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_MIXER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, EvoMachineInstanceFactories.GCYM_MIXING_VAT);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_electrolyzer")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_ELECTROLYZER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_electromagnet")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_ELECTROMAGNET(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_packer")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_PACKER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_assembler")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_ASSEMBLER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_circuit_assembler")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_CIRCUIT_ASSEMBLER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_arc_smelter")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_ARC_SMELTER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_engraving_laser")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_ENGRAVING_LASER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_sifting_funnel")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_SIFTING_FUNNEL(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=alloy_blast_smelter")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<CoiledElectricMB> ALLOY_BLAST_SMELTER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        evoc$pending = b -> b.recipeModifiers(EvoRecipeModifiers::ebfOverclock)
                .additionalDisplay((controller, syncManager) -> {
                    if (!(controller instanceof CoiledElectricMB coilMachine))
                        return Collections.emptyList();
                    BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                            () -> new BooleanSyncValue(controller::isFormed));
                    IntSyncValue coilTemperature = syncManager.getOrCreateSyncHandler("coilTemperature", IntSyncValue.class,
                            () -> new IntSyncValue(() -> coilMachine.getCoilType().getCoilTemperature()));
                    IntSyncValue machineTier = syncManager.getOrCreateSyncHandler("machineTier", IntSyncValue.class,
                            () -> new IntSyncValue(coilMachine::getTier));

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
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_autoclave")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_AUTOCLAVE(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_material_press")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_MATERIAL_PRESS(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_brewer")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_BREWER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_cutter")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_CUTTER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, info -> new StandardElectricMB(info, new LatheRecipeLogic()));
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_distillery")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_DISTILLERY(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, DistillationTowerMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_extractor")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_EXTRACTOR(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_extruder")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_EXTRUDER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_solidifier")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_SOLIDIFIER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_wiremill")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_WIREMILL(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_welder")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_WELDER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=large_spooler")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> LARGE_SPOOLER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=rotary_hearth_furnace")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<CoiledElectricMB> ROTARY_HEARTH_FURNACE(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        evoc$pending = b -> b.recipeModifiers(GTRecipeModifiers.PARALLEL_HATCH, EvoRecipeModifiers::ebfOverclock, GTRecipeModifiers.BATCH_MODE)
                .additionalDisplay((controller, syncManager) -> {
                    if (!(controller instanceof CoiledElectricMB coilMachine))
                        return Collections.emptyList();
                    BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                            () -> new BooleanSyncValue(controller::isFormed));
                    IntSyncValue coilTemperature = syncManager.getOrCreateSyncHandler("coilTemperature", IntSyncValue.class,
                            () -> new IntSyncValue(() -> coilMachine.getCoilType().getCoilTemperature()));
                    IntSyncValue machineTier = syncManager.getOrCreateSyncHandler("machineTier", IntSyncValue.class,
                            () -> new IntSyncValue(coilMachine::getTier));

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
    @Redirect(method = "<clinit>", slice = @Slice(from = @At(value = "CONSTANT", args = "stringValue=mega_vacuum_freezer")), at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/GTRegistrate;multiblock(Ljava/lang/String;Lcom/gregtechceu/gtceu/api/machine/MachineInstanceFactory;)Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;", ordinal = 0), remap = false, require = 1)
    private static MultiblockMachineBuilder<StandardElectricMB> MEGA_VACUUM_FREEZER(GTRegistrate registrate, String name, MachineInstanceFactory<CoiledElectricMB> blockEntityFactory) {
        return registrate.multiblock(name, StandardElectricMB::new);
    }

    @WrapOperation(method = "<clinit>", remap = false, at = @At(value = "INVOKE", target = "Lcom/gregtechceu/gtceu/api/registry/registrate/builder/MultiblockMachineBuilder;register()Lcom/gregtechceu/gtceu/api/registry/registrate/entry/MachineEntry;"))
    private static MachineEntry<MultiblockMachineDefinition> evoc$applyPending(MultiblockMachineBuilder<?> builder, Operation<MachineEntry<MultiblockMachineDefinition>> original) {
        var p = evoc$pending;
        evoc$pending = null;
        if (p != null) p.accept(builder);
        return original.call(builder);
    }
}
