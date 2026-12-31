package io.github.createtechified.evolutioncore.common.data.machine.electric;

import brachy.modularui.api.widget.IWidget;
import brachy.modularui.value.sync.PanelSyncManager;
import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.machine.trait.recipe.RecipeLogic;
import com.gregtechceu.gtceu.common.mui.GTMultiblockTextUtil;
import io.github.createtechified.evolutioncore.common.data.utils.EvoMultiblockTextUtil;
import net.minecraft.MethodsReturnNonnullByDefault;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.ArrayList;
import java.util.List;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class StandardElectricMB extends WorkableElectricMultiblockMachine {
    public StandardElectricMB(BlockEntityCreationInfo info, RecipeLogic recipeLogic) {
        super(info, recipeLogic);
    }
    public StandardElectricMB(BlockEntityCreationInfo info) {
        super(info);
    }

    @Override
    public List<IWidget> getWidgetsForDisplay(PanelSyncManager syncManager) {
        List<IWidget> widgets = new ArrayList<>();
        widgets.add(GTMultiblockTextUtil.addEnergyUsageExactLine(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addUnformedWarning(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addWorkingStatusLine(this, syncManager));
        widgets.addAll(GTMultiblockTextUtil.addRecipeFailReasonLines(this, syncManager));
        widgets.add(EvoMultiblockTextUtil.addProgressLine(this, syncManager));
        widgets.add(EvoMultiblockTextUtil.addInputLines(this, syncManager));
        widgets.add(EvoMultiblockTextUtil.addOutputLines(this, syncManager));
        return widgets;
    }
}
