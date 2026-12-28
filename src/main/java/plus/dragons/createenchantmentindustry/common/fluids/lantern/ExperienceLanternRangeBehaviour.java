/*
 * Copyright (C) 2025  DragonsPlus
 * SPDX-License-Identifier: LGPL-3.0-or-later
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package plus.dragons.createenchantmentindustry.common.fluids.lantern;

import com.simibubi.create.foundation.blockEntity.behaviour.BehaviourType;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueBoxTransform;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsBoard;
import com.simibubi.create.foundation.blockEntity.behaviour.ValueSettingsFormatter;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueBehaviour;
import java.util.stream.IntStream;
import net.createmod.catnip.math.VecHelper;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import plus.dragons.createenchantmentindustry.util.CEILang;

public class ExperienceLanternRangeBehaviour extends ScrollValueBehaviour {
    public static final BehaviourType<ExperienceLanternRangeBehaviour> TYPE = new BehaviourType<>("experience_lantern_range");
    private static final String RANGE = "PlayerDrainRange";
    private static final int MAX_RANGE = 4;

    public ExperienceLanternRangeBehaviour(ExperienceLanternBlockEntity lantern) {
        super(CEILang.translate("gui.experience_lantern.player_range").component(), lantern, new RangeTransform());
        between(1, MAX_RANGE);
        value = 1;
    }

    @Override
    public BehaviourType<?> getType() {
        return TYPE;
    }

    @Override
    public void write(CompoundTag nbt, Provider registries, boolean clientPacket) {
        nbt.putInt(RANGE, getValue());
    }

    @Override
    public void read(CompoundTag nbt, Provider registries, boolean clientPacket) {
        value = readRange(nbt);
    }

    static int readRange(@Nullable CompoundTag nbt) {
        return nbt == null ? 1 : Mth.clamp(nbt.getInt(RANGE), 1, MAX_RANGE);
    }

    @Override
    public ValueSettingsBoard createBoard(Player player, BlockHitResult hitResult) {
        return new ValueSettingsBoard(
                label,
                0,
                MAX_RANGE,
                IntStream.rangeClosed(1, MAX_RANGE)
                        .<Component>mapToObj(range -> Component.literal(Integer.toString(range)))
                        .toList(),
                new ValueSettingsFormatter(settings -> Component.literal(Integer.toString(settings.row() + 1))));
    }

    @Override
    public void setValueSettings(Player player, ValueSettings settings, boolean ctrlDown) {
        int range = Mth.clamp(settings.row(), 0, MAX_RANGE - 1) + 1;
        if (range == getValue())
            return;
        setValue(range);
        playFeedbackSound(this);
    }

    @Override
    public ValueSettings getValueSettings() {
        return new ValueSettings(getValue() - 1, 0);
    }

    private static class RangeTransform extends ValueBoxTransform.Sided {
        @Override
        protected Vec3 getSouthLocation() {
            return VecHelper.voxelSpace(8, 8, 16.25);
        }

        @Override
        protected boolean isSideActive(BlockState state, Direction direction) {
            return direction == state.getValue(ExperienceLanternBlock.FACING);
        }
    }
}
