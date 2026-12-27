package io.github.createtechified.evolutioncore.mixin.gt;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.fluids.FluidState;
import com.gregtechceu.gtceu.api.fluids.GTFluid;
import com.gregtechceu.gtceu.api.transfer.fluid.CustomFluidTank;
import com.gregtechceu.gtceu.common.blockentity.FluidPipeBlockEntity;
import net.minecraft.core.Direction;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.Predicate;

@Mixin(FluidPipeBlockEntity.class)
public abstract class FluidPipeBlockEntityMixin {
    @Unique
    private boolean evoc$isFluidLiquid(FluidStack stack) {
        if (stack == null || stack.isEmpty()) return false;
        Fluid fluid = stack.getFluid();
        if (fluid instanceof GTFluid gtFluid) {
            FluidState s = gtFluid.getState();
            return s != FluidState.GAS/* && s != FluidState.PLASMA*/; // Don't include plasma check for now.
        }
        return true;
    }

    @Inject(method = "getFluidCapFilter", at = @At("RETURN"), cancellable = true)
    private void evoc$filterFluidCap(@Nullable Direction side, IO io, CallbackInfoReturnable<Predicate<FluidStack>> cir) {
        Predicate<FluidStack> original = cir.getReturnValue();
        cir.setReturnValue(stack -> original.test(stack) && evoc$isFluidLiquid(stack));
    }

    @Inject(method = "distributeFluid", at = @At("HEAD"), cancellable = true)
    private void evoc$blockDistributeFluid(int channel, CustomFluidTank tank, FluidStack fluid, CallbackInfo ci) {
        if (!evoc$isFluidLiquid(fluid)) {
            ci.cancel();
        }
    }
}
