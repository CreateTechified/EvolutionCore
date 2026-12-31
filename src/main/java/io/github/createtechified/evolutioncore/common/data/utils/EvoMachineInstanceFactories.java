package io.github.createtechified.evolutioncore.common.data.utils;

import com.gregtechceu.gtceu.api.machine.MachineInstanceFactory;
import com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection;
import com.gregtechceu.gtceu.common.machine.trait.multiblock.MultiblockFluidRendererTrait;
import io.github.createtechified.evolutioncore.common.data.machine.electric.StandardElectricMB;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.ApiStatus;

import java.util.HashSet;
import java.util.Set;

@ApiStatus.NonExtendable
public interface EvoMachineInstanceFactories {
    MachineInstanceFactory<StandardElectricMB> GCYM_CHEMICAL_BATH = (info) -> {
        var machine = new StandardElectricMB(info);

        // Attach fluid render behaviour
        machine.attachPersistentTrait("fluidRendererTrait", new MultiblockFluidRendererTrait(() -> {
            var frontFace = machine.getFrontFacing();
            var upwardFace = machine.getUpwardsFacing();
            Direction up = RelativeDirection.UP.getRelativeFacing(frontFace, upwardFace, machine.isFlipped());
            Direction back = frontFace.getOpposite();
            Direction clockWise = RelativeDirection.RIGHT.getRelativeFacing(frontFace, upwardFace, machine.isFlipped());
            Direction counterClockWise = RelativeDirection.LEFT.getRelativeFacing(frontFace, upwardFace,
                    machine.isFlipped());

            BlockPos pos = machine.getBlockPos();
            BlockPos center = pos.relative(up);

            Set<BlockPos> offsets = new HashSet<>();

            for (int i = 0; i < 5; i++) {
                center = center.relative(back);
                offsets.add(center.subtract(pos));
                offsets.add(center.relative(clockWise).subtract(pos));
                offsets.add(center.relative(counterClockWise).subtract(pos));
            }
            return offsets;
        }));

        return machine;
    };

    MachineInstanceFactory<StandardElectricMB> GCYM_MIXING_VAT = (info) -> {
        var machine = new StandardElectricMB(info);

        // Attach fluid render behaviour
        machine.attachPersistentTrait("fluidRendererTrait", new MultiblockFluidRendererTrait(() -> {
            var frontFace = machine.getFrontFacing();
            var upwardFace = machine.getUpwardsFacing();
            var flipped = machine.isFlipped();
            Direction up = RelativeDirection.UP.getRelativeFacing(frontFace, upwardFace, flipped);
            Direction back = frontFace.getOpposite();
            Direction clockWise = RelativeDirection.RIGHT.getRelativeFacing(frontFace, upwardFace, flipped);
            Direction counterClockWise = RelativeDirection.LEFT.getRelativeFacing(frontFace, upwardFace, flipped);

            BlockPos pos = machine.getBlockPos();
            BlockPos center = pos.relative(up, 3);

            Set<BlockPos> offsets = new HashSet<>();

            for (int i = 0; i < 3; i++) {
                center = center.relative(back);
                if (i % 2 == 0) {
                    offsets.add(center.subtract(pos));
                }
                offsets.add(center.relative(clockWise).subtract(pos));
                offsets.add(center.relative(counterClockWise).subtract(pos));
            }
            return offsets;
        }));

        return machine;
    };
}
