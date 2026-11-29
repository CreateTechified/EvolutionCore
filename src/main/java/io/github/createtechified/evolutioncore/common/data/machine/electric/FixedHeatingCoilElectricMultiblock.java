package io.github.createtechified.evolutioncore.common.data.machine.electric;

import brachy.modularui.api.drawable.IDrawable;
import brachy.modularui.api.widget.IWidget;
import brachy.modularui.drawable.ColorType;
import brachy.modularui.drawable.UITexture;
import brachy.modularui.factory.PosGuiData;
import brachy.modularui.screen.UISettings;
import brachy.modularui.value.sync.PanelSyncManager;
import brachy.modularui.widget.ParentWidget;
import brachy.modularui.widgets.layout.Flow;
import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.machine.trait.recipe.RecipeLogic;
import com.gregtechceu.gtceu.api.multiblock.error.CoilMatchingError;
import com.gregtechceu.gtceu.api.sync_system.annotations.SyncToClient;
import com.gregtechceu.gtceu.common.block.CoilBlock;
import com.gregtechceu.gtceu.common.mui.GTMultiblockTextUtil;
import io.github.createtechified.evolutioncore.common.data.utils.EvoMultiblockTextUtil;
import lombok.Getter;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.List;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class FixedHeatingCoilElectricMultiblock extends WorkableElectricMultiblockMachine {
    private ICoilType coilType = CoilBlock.CoilType.CUPRONICKEL;

    @SyncToClient
    @Getter
    private ResourceLocation coilTexture = CoilBlock.CoilType.CUPRONICKEL.getTexture();

    public FixedHeatingCoilElectricMultiblock(BlockEntityCreationInfo info, RecipeLogic recipeLogic) {
        super(info, recipeLogic);
    }
    public FixedHeatingCoilElectricMultiblock(BlockEntityCreationInfo info) {
        super(info);
    }

    public ICoilType getCoilType() {
        return coilType;
    }

    @Override
    public void formStructure(String substructureName) {
        super.formStructure(substructureName);
        var cache = patternStates.get(substructureName).getCache();
        ICoilType coilType = null;
        ResourceLocation coilTexture = null;
        for (var entry : cache.long2ObjectEntrySet()) {
            var state = entry.getValue().getBlockState();
            if (state.getBlock() instanceof CoilBlock coil) {
                if (GTCEuAPI.HEATING_COILS.containsKey(coil.coilType)) {
                    if (coilType == null) coilType = coil.coilType;
                    if (coilTexture == null) coilTexture = coil.coilType.getTexture();
                    else {
                        if (coilType != coil.coilType) {
                            patternStates.get(substructureName).setError(
                                    new CoilMatchingError(BlockPos.of(entry.getLongKey()), coilType, coil.coilType));
                            invalidateStructure(substructureName);
                            return;
                        }
                    }
                }
            }
        }
        if (coilType != null) {
            this.coilType = coilType;
            this.coilTexture = coilTexture;
            getSyncDataHolder().markClientSyncFieldDirty("coilTexture");
        }
    }

    @Override
    public List<IWidget> getWidgetsForDisplay(PanelSyncManager syncManager) {
        List<IWidget> widgets = new ArrayList<>();
        //widgets.add(GTMultiblockTextUtil.addEnergyTierLine(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addEnergyUsageExactLine(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addUnformedWarning(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addWorkingStatusLine(this, syncManager));
        widgets.addAll(GTMultiblockTextUtil.addRecipeFailReasonLines(this, syncManager));
        widgets.add(EvoMultiblockTextUtil.addProgressLine(this, syncManager));
        widgets.add(EvoMultiblockTextUtil.addInputLines(this, syncManager));
        widgets.add(EvoMultiblockTextUtil.addOutputLines(this, syncManager));
        return widgets;
    }

    @Override
    public void buildMainUI(ParentWidget<?> mainWidget, PosGuiData guiData, PanelSyncManager syncManager,
                            UISettings settings) {
        IDrawable leftTop = new UITexture.Builder()
                .location(coilTexture)
                .subAreaUV(0f, 0f, 7f / 16f, 4f / 16f)
                .colorType(ColorType.DEFAULT)
                .build();

        IDrawable leftMiddle = new UITexture.Builder()
                .location(coilTexture)
                .imageSize(16, 16)
                .subAreaUV(0f, 4f / 16f, 7f / 16f, 12f / 16f)
                .colorType(ColorType.DEFAULT)
                .tiled(7, 8)
                .build();

        IDrawable leftBottom = new UITexture.Builder()
                .location(coilTexture)
                .subAreaUV(0f, 12f / 16f, 7f / 16f, 16f / 16f)
                .colorType(ColorType.DEFAULT)
                .build();

        IDrawable rightBottom = new UITexture.Builder()
                .location(coilTexture)
                .subAreaUV(7f / 16f, 4f / 16f, 0f, 0f / 16f)
                .colorType(ColorType.DEFAULT)
                .build();

        IDrawable rightMiddle = new UITexture.Builder()
                .location(coilTexture)
                .imageSize(16, 16)
                .subAreaUV(7f / 16f, 12f / 16f, 0f, 4f / 16f)
                .colorType(ColorType.DEFAULT)
                .tiled(7, 8)
                .build();

        IDrawable rightTop = new UITexture.Builder()
                .location(coilTexture)
                .subAreaUV(7f / 16f, 16f / 16f, 0f, 12f / 16f)
                .colorType(ColorType.DEFAULT)
                .build();

        mainWidget
                .child(Flow.row().height(MULTI_UI_TEXT_PANEL_HEIGHT).coverChildrenWidth()
                        .child(Flow.col().coverChildrenWidth()
                                .child(new IDrawable.DrawableWidget(leftTop).size(7, 4))
                                .child(new IDrawable.DrawableWidget(leftMiddle).size(7, MULTI_UI_TEXT_PANEL_HEIGHT - 8))
                                .child(new IDrawable.DrawableWidget(leftBottom).size(7, 4)))
                        .child(getMainTextPanel(syncManager))
                        .child(Flow.col().coverChildrenWidth()
                                .child(new IDrawable.DrawableWidget(rightTop).size(7, 4))
                                .child(new IDrawable.DrawableWidget(rightMiddle).size(7,
                                        MULTI_UI_TEXT_PANEL_HEIGHT - 8))
                                .child(new IDrawable.DrawableWidget(rightBottom).size(7, 4))));
    }
}
