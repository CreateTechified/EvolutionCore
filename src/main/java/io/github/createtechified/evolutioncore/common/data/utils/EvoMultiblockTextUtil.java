package io.github.createtechified.evolutioncore.common.data.utils;

import appeng.util.ReadableNumberConverter;
import brachy.modularui.api.drawable.IDrawable;
import brachy.modularui.api.drawable.Text;
import brachy.modularui.drawable.FluidDrawable;
import brachy.modularui.drawable.ItemDrawable;
import brachy.modularui.screen.RichTooltip;
import brachy.modularui.utils.Alignment;
import brachy.modularui.value.sync.BooleanSyncValue;
import brachy.modularui.value.sync.DoubleSyncValue;
import brachy.modularui.value.sync.DynamicLinkedSyncHandler;
import brachy.modularui.value.sync.GenericSyncValue;
import brachy.modularui.value.sync.IntSyncValue;
import brachy.modularui.value.sync.LongSyncValue;
import brachy.modularui.value.sync.PanelSyncManager;
import brachy.modularui.widget.Widget;
import brachy.modularui.widgets.TextWidget;
import brachy.modularui.widgets.dynamic.DynamicWidget;
import brachy.modularui.widgets.layout.Flow;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.recipe.FluidRecipeCapability;
import com.gregtechceu.gtceu.api.capability.recipe.ItemRecipeCapability;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableMultiblockMachine;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.content.Content;
import com.gregtechceu.gtceu.api.recipe.ingredient.IntProviderFluidIngredient;
import com.gregtechceu.gtceu.api.recipe.ingredient.IntProviderIngredient;
import com.gregtechceu.gtceu.common.mui.GTByteBufAdapters;
import com.gregtechceu.gtceu.common.mui.GTMultiblockTextUtil;
import com.gregtechceu.gtceu.utils.lang.FormattingUtil;
import io.github.createtechified.evolutioncore.Reference;
import io.github.createtechified.evolutioncore.common.data.machine.steam.HPSteamMB;
import io.github.createtechified.evolutioncore.common.data.machine.steam.LPSteamMB;
import net.minecraft.ChatFormatting;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.fluids.FluidStack;

import java.util.Optional;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public class EvoMultiblockTextUtil {
    // LPSteamParallelMultiblockMachine
    public static TextWidget<?> addEnergyTierLine(LPSteamMB rlMachine, PanelSyncManager syncManager) {
        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(rlMachine::isFormed));

        IntSyncValue tier = syncManager.getOrCreateSyncHandler("energyTier", IntSyncValue.class,
                () -> new IntSyncValue(rlMachine::getRecipeTier));

        return Text.dynamic(() -> {
                    Component voltageName = Component.literal(GTValues.VNF[tier.getIntValue()]);
                    return Component.translatable(
                            "gui.gtceu.machine.max_recipe_tier",
                            voltageName).withStyle(ChatFormatting.GRAY);
                })
                .asWidget()
                .tooltip(new RichTooltip().add(Component.translatable("gui.gtceu.machine.max_recipe_tier_hover")
                        .withStyle(ChatFormatting.GRAY)))
                .setEnabledIf(widget -> isFormed.getBoolValue());
    }
    public static Flow addEnergyUsageLine(LPSteamMB weMachine, PanelSyncManager syncManager) {
        LongSyncValue maxEnergyUsage = syncManager.getOrCreateSyncHandler("maxEnergyUsage", LongSyncValue.class,
                () -> new LongSyncValue(() -> GTValues.V[weMachine.getRecipeTier()]));
        LongSyncValue voltage = syncManager.getOrCreateSyncHandler("machineVoltage", LongSyncValue.class,
                () -> new LongSyncValue(weMachine::getDisplayRecipeVoltage));

        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isFormed));

        Reference.LOGGER.info("addEnergyUsageLine: maxEnergyUsage = {}, voltage = {}", maxEnergyUsage.getLongValue(), voltage.getLongValue());
        return GTMultiblockTextUtil.buildAmpVoltEutHoverLine(
                () -> Component.translatable("gui.gtceu.machine.max_eut",
                                GTMultiblockTextUtil.buildAmpVoltComponent(maxEnergyUsage, voltage), maxEnergyUsage.getLongValue())
                        .withStyle(ChatFormatting.GRAY),
                GTMultiblockTextUtil.buildEutHoverTooltip(maxEnergyUsage, true),
                ($ -> isFormed.getBoolValue()));
    }
    public static Flow addEnergyUsageExactLine(LPSteamMB weMachine, PanelSyncManager syncManager) {
        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isFormed));
        BooleanSyncValue isActive = syncManager.getOrCreateSyncHandler("isActive", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isActive));
        BooleanSyncValue isWaiting = syncManager.getOrCreateSyncHandler("isWaiting", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isWaiting));
        BooleanSyncValue isSuspend = syncManager.getOrCreateSyncHandler("isSuspend", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isSuspend));
        LongSyncValue energyUsage = syncManager.getOrCreateSyncHandler("energyUsage", LongSyncValue.class,
                () -> new LongSyncValue(weMachine::getRecipeEUt));
        LongSyncValue displayVoltage = syncManager.getOrCreateSyncHandler("machineVoltage", LongSyncValue.class,
                () -> new LongSyncValue(weMachine::getRecipeVoltage));

        Supplier<Component> productionLine = () -> {
            if (isWaiting.getBoolValue() || isSuspend.getBoolValue()) {
                return Component.translatable(("gui.gtceu.machine.energy_using_waiting"),
                                GTMultiblockTextUtil.buildAmpVoltComponent(energyUsage, displayVoltage))
                        .withStyle(ChatFormatting.GRAY);
            } else {
                return Component.translatable(("gui.gtceu.machine.energy_using"),
                                GTMultiblockTextUtil.buildAmpVoltComponent(energyUsage, displayVoltage))
                        .withStyle(ChatFormatting.GRAY);
            }
        };

        Reference.LOGGER.info("addEnergyUsageExactLine: energyUsage = {}, displayVoltage = {}", energyUsage.getLongValue(), displayVoltage.getLongValue());
        return GTMultiblockTextUtil.buildAmpVoltEutHoverLine(productionLine,
                GTMultiblockTextUtil.buildEutHoverTooltip(energyUsage, false),
                (flow -> isFormed.getBoolValue() && isActive.getBoolValue()));
    }
    // HPSteamParallelMultiblockMachine
    public static TextWidget<?> addEnergyTierLine(HPSteamMB rlMachine, PanelSyncManager syncManager) {
        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(rlMachine::isFormed));

        IntSyncValue tier = syncManager.getOrCreateSyncHandler("energyTier", IntSyncValue.class,
                () -> new IntSyncValue(rlMachine::getRecipeTier));

        return Text.dynamic(() -> {
                    Component voltageName = Component.literal(GTValues.VNF[tier.getIntValue()]);
                    return Component.translatable(
                            "gui.gtceu.machine.max_recipe_tier",
                            voltageName).withStyle(ChatFormatting.GRAY);
                })
                .asWidget()
                .tooltip(new RichTooltip().add(Component.translatable("gui.gtceu.machine.max_recipe_tier_hover")
                        .withStyle(ChatFormatting.GRAY)))
                .setEnabledIf(widget -> isFormed.getBoolValue());
    }
    public static Flow addEnergyUsageLine(HPSteamMB weMachine, PanelSyncManager syncManager) {
        LongSyncValue maxEnergyUsage = syncManager.getOrCreateSyncHandler("maxEnergyUsage", LongSyncValue.class,
                () -> new LongSyncValue(() -> GTValues.V[weMachine.getRecipeTier()]));
        LongSyncValue voltage = syncManager.getOrCreateSyncHandler("machineVoltage", LongSyncValue.class,
                () -> new LongSyncValue(weMachine::getDisplayRecipeVoltage));

        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isFormed));

        return GTMultiblockTextUtil.buildAmpVoltEutHoverLine(
                () -> Component.translatable("gui.gtceu.machine.max_eut",
                                GTMultiblockTextUtil.buildAmpVoltComponent(maxEnergyUsage, voltage), maxEnergyUsage.getLongValue())
                        .withStyle(ChatFormatting.GRAY),
                GTMultiblockTextUtil.buildEutHoverTooltip(maxEnergyUsage, true),
                ($ -> isFormed.getBoolValue()));
    }
    public static Flow addEnergyUsageExactLine(HPSteamMB weMachine, PanelSyncManager syncManager) {
        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isFormed));
        BooleanSyncValue isActive = syncManager.getOrCreateSyncHandler("isActive", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isActive));
        BooleanSyncValue isWaiting = syncManager.getOrCreateSyncHandler("isWaiting", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isWaiting));
        BooleanSyncValue isSuspend = syncManager.getOrCreateSyncHandler("isSuspend", BooleanSyncValue.class,
                () -> new BooleanSyncValue(weMachine::isSuspend));
        LongSyncValue energyUsage = syncManager.getOrCreateSyncHandler("energyUsage", LongSyncValue.class,
                () -> new LongSyncValue(weMachine::getRecipeEUt));
        LongSyncValue displayVoltage = syncManager.getOrCreateSyncHandler("machineVoltage", LongSyncValue.class,
                () -> new LongSyncValue(weMachine::getRecipeVoltage));

        Supplier<Component> productionLine = () -> {
            if (isWaiting.getBoolValue() || isSuspend.getBoolValue()) {
                return Component.translatable(("gui.gtceu.machine.energy_using_waiting"),
                                GTMultiblockTextUtil.buildAmpVoltComponent(energyUsage, displayVoltage))
                        .withStyle(ChatFormatting.GRAY);
            } else {
                return Component.translatable(("gui.gtceu.machine.energy_using"),
                                GTMultiblockTextUtil.buildAmpVoltComponent(energyUsage, displayVoltage))
                        .withStyle(ChatFormatting.GRAY);
            }
        };

        return GTMultiblockTextUtil.buildAmpVoltEutHoverLine(productionLine,
                GTMultiblockTextUtil.buildEutHoverTooltip(energyUsage, false),
                (flow -> isFormed.getBoolValue() && isActive.getBoolValue()));
    }

    // Agnostic
    public static TextWidget<?> addProgressLine(WorkableMultiblockMachine rlMachine, PanelSyncManager syncManager) {
        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(rlMachine::isFormed));

        BooleanSyncValue isActive = syncManager.getOrCreateSyncHandler("isActive", BooleanSyncValue.class,
                () -> new BooleanSyncValue(() -> rlMachine.getRecipeLogic().isActive()));
        IntSyncValue currentProgress = syncManager.getOrCreateSyncHandler("currentProgress", IntSyncValue.class,
                () -> new IntSyncValue(() -> rlMachine.getRecipeLogic().getProgress()));
        IntSyncValue maxProgress = syncManager.getOrCreateSyncHandler("maxProgress", IntSyncValue.class,
                () -> new IntSyncValue(() -> rlMachine.getRecipeLogic().getMaxProgress()));
        DoubleSyncValue progressPercent = syncManager.getOrCreateSyncHandler("progressPercent", DoubleSyncValue.class,
                () -> new DoubleSyncValue(() -> rlMachine.getRecipeLogic().getProgressPercent()));

        return Text.dynamic(() -> {
                    int progress = (int) (progressPercent.getDoubleValue() * 100.f);
                    float current = (float) currentProgress.getDoubleValue() / 20.f;
                    float max = (float) maxProgress.getDoubleValue() / 20.f;
                    return Component.translatable("evolutioncore.multiblock.progress",
                                    String.format("%.2f", current), String.format("%.2f", max), progress)
                            .withStyle(ChatFormatting.GRAY);
                })
                .asWidget()
                .setEnabledIf(widget -> isFormed.getBoolValue() && isActive.getBoolValue());
    }

    @SuppressWarnings("unchecked")
    public static DynamicWidget<?> addInputLines(WorkableMultiblockMachine rlmachine,
                                                  PanelSyncManager syncManager) {
        GenericSyncValue<RegistryFriendlyByteBuf, GTRecipe> recipeSyncValue = (GenericSyncValue<RegistryFriendlyByteBuf, GTRecipe>) syncManager
                .getOrCreateSyncHandler(
                        "GTRecipe",
                        GenericSyncValue.class,
                        () -> GenericSyncValue.<RegistryFriendlyByteBuf, GTRecipe>builder(GTRecipe.class)
                                .getter(() -> rlmachine.getRecipeLogic().getLastUnrolledRecipe())
                                .setter((newRecipe) -> {})
                                .adapter(GTByteBufAdapters.GTRECIPE)
                                .nullable()
                                .copy(GTRecipe::copy)
                                .build());

        BooleanSyncValue hasRunningRecipe = syncManager.getOrCreateSyncHandler("hasRunningRecipe",
                BooleanSyncValue.class,
                () -> new BooleanSyncValue(() -> rlmachine.getRecipeLogic().getLastRecipe() != null));

        DynamicLinkedSyncHandler<RegistryFriendlyByteBuf, GenericSyncValue<RegistryFriendlyByteBuf, GTRecipe>> dynamicLinkedSyncHandler = new DynamicLinkedSyncHandler<>(
                recipeSyncValue)
                .widgetProvider((syncManager1, recipeSyncHandler) -> {
                    var list = Flow.column()
                            .childPadding(2)
                            .widthRel(1)
                            .coverChildrenHeight()
                            .crossAxisAlignment(Alignment.CrossAxis.START);
                    GTRecipe recipe = recipeSyncHandler.getValue();
                    if (recipe == null) return list;
                    var inputs = Flow.row().coverChildren().childPadding(2).child(Text.lang("evolutioncore.multiblock.inputs").withStyle(ChatFormatting.GRAY).asWidget());

                    for (var input : recipe.getInputContents(ItemRecipeCapability.CAP)) {
                        var widget = createItemLine(input, recipe);
                        if (widget.isEmpty()) continue;
                        inputs.child(widget.get());
                    }

                    for (var input : recipe.getInputContents(FluidRecipeCapability.CAP)) {
                        var widget = createFluidLine(input, recipe);
                        if (widget.isEmpty()) continue;
                        inputs.child(widget.get());
                    }

                    list.child(inputs);
                    return list;
                });

        return new DynamicWidget<>()
                .widthRel(1)
                .coverChildrenHeight()
                .syncHandler(dynamicLinkedSyncHandler)
                .setEnabledIf(w -> hasRunningRecipe.getBoolValue());
    }

    @SuppressWarnings("unchecked")
    public static DynamicWidget<?> addOutputLines(WorkableMultiblockMachine rlmachine,
                                                  PanelSyncManager syncManager) {
        GenericSyncValue<RegistryFriendlyByteBuf, GTRecipe> recipeSyncValue = (GenericSyncValue<RegistryFriendlyByteBuf, GTRecipe>) syncManager
                .getOrCreateSyncHandler(
                        "GTRecipe",
                        GenericSyncValue.class,
                        () -> GenericSyncValue.<RegistryFriendlyByteBuf, GTRecipe>builder(GTRecipe.class)
                                .getter(() -> rlmachine.getRecipeLogic().getLastUnrolledRecipe())
                                .setter((newRecipe) -> {})
                                .adapter(GTByteBufAdapters.GTRECIPE)
                                .nullable()
                                .copy(GTRecipe::copy)
                                .build());

        BooleanSyncValue hasRunningRecipe = syncManager.getOrCreateSyncHandler("hasRunningRecipe",
                BooleanSyncValue.class,
                () -> new BooleanSyncValue(() -> rlmachine.getRecipeLogic().getLastRecipe() != null));

        DynamicLinkedSyncHandler<RegistryFriendlyByteBuf, GenericSyncValue<RegistryFriendlyByteBuf, GTRecipe>> dynamicLinkedSyncHandler = new DynamicLinkedSyncHandler<>(
                recipeSyncValue)
                .widgetProvider((syncManager1, recipeSyncHandler) -> {
                    var list = Flow.column()
                            .childPadding(2)
                            .widthRel(1)
                            .coverChildrenHeight()
                            .crossAxisAlignment(Alignment.CrossAxis.START);
                    GTRecipe recipe = recipeSyncHandler.getValue();
                    if (recipe == null) return list;
                    var outputs = Flow.row().coverChildren().childPadding(2).child(Text.lang("evolutioncore.multiblock.outputs").withStyle(ChatFormatting.GRAY).asWidget());

                    for (var output : recipe.getOutputContents(ItemRecipeCapability.CAP)) {
                        var widget = createItemLine(output, recipe);
                        if (widget.isEmpty()) continue;
                        outputs.child(widget.get());
                    }

                    for (var output : recipe.getOutputContents(FluidRecipeCapability.CAP)) {
                        var widget = createFluidLine(output, recipe);
                        if (widget.isEmpty()) continue;
                        outputs.child(widget.get());
                    }

                    list.child(outputs);
                    return list;
                });

        return new DynamicWidget<>()
                .widthRel(1)
                .coverChildrenHeight()
                .syncHandler(dynamicLinkedSyncHandler)
                .setEnabledIf(w -> hasRunningRecipe.getBoolValue());
    }

    // Helpers
    public static Optional<Widget<?>> createItemLine(Content itemOutput, GTRecipe recipe) {
        int runs = recipe.getTotalRuns();
        ItemStack stack;
        int count;
        double countD = 1;
        if (itemOutput.content() instanceof IntProviderIngredient provider) {
            stack = provider.getMaxSizeStack();
            if (itemOutput.chance() < itemOutput.maxChance()) {
                countD = countD * runs * itemOutput.chance() / itemOutput.maxChance();
            }
            countD = countD * provider.getMidRoll();
        } else {
            var stacks = ItemRecipeCapability.CAP.of(itemOutput.content()).getItems();
            if (stacks.length == 0) return Optional.empty();
            stack = stacks[0].copy();
            count = stack.getCount();
            countD *= count;
            if (itemOutput.chance() < itemOutput.maxChance()) {
                countD = countD * runs * itemOutput.chance() / itemOutput.maxChance();
            }
        }
        count = Math.max(1, (int) Math.round(countD));
        stack.setCount(1);

        return Optional.of(
                new ItemDrawable(stack).asWidget()
                        .size(14)
                        .overlay(countOverlay(formatItems(count)))
                        .tooltip(r -> r.addFromItem(stack)));
    }

    public static Optional<Widget<?>> createFluidLine(Content fluidOutput, GTRecipe recipe) {
        int runs = recipe.getTotalRuns();
        FluidStack stack;
        int amount;
        double amountD = 1;
        if (fluidOutput.content() instanceof IntProviderFluidIngredient provider) {
            stack = provider.getMaxSizeStack();
            if (fluidOutput.chance() < fluidOutput.maxChance()) {
                amountD = amountD * runs * fluidOutput.chance() / fluidOutput.maxChance();
            }
            amountD = amountD * provider.getMidRoll();
        } else {
            var stacks = FluidRecipeCapability.CAP.of(fluidOutput.content()).getFluids();
            if (stacks.length == 0) return Optional.empty();
            stack = stacks[0].copy();
            amount = stack.getAmount();
            amountD *= amount;
            if (fluidOutput.chance() < fluidOutput.maxChance()) {
                amountD = amountD * runs * fluidOutput.chance() / fluidOutput.maxChance();
            }
        }
        amount = Math.max(1, (int) Math.round(amountD));
        stack.setAmount(amount);

        return Optional.of(
                new FluidDrawable(stack).asWidget()
                        .size(14)
                        .overlay(countOverlay(formatFluids(amount)))
                        .tooltip(r -> {
                            r.add(stack.getHoverName());
                            r.newLine();
                            r.add(Text.str(FormattingUtil.formatBuckets(stack.getAmount())));
                        }));
    }

    private static IDrawable countOverlay(String label) {
        var text = Text.str(label)
                .alignment(Alignment.BottomRight)
                .scale(0.5f)
                .shadow(true);

        return (context, x, y, width, height, theme) -> {
            var pose = context.getGraphics().pose();
            pose.pushPose();
            pose.translate(0, 0, 200);
            text.withStyle(ChatFormatting.WHITE).draw(context, x, y, width, height, theme);
            pose.popPose();
        };
    }
    private static String formatFluids(long mB) {
        return FormattingUtil.formatNumberReadable(mB, true, FormattingUtil.DECIMAL_FORMAT_0F, "B");
    } // ^ | Might look a bit ass at times... oh well.
    private static String formatItems(long count) {
        return ReadableNumberConverter.format(count, 4);
    } // ^ | Yes, this uses an AE2 class. I'm lazy, deal with it.
}
