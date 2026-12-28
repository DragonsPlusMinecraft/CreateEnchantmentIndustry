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

package plus.dragons.createenchantmentindustry.integration.apotheosis.common.logistics.attributes;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.content.logistics.item.filter.attribute.ItemAttribute;
import com.simibubi.create.content.logistics.item.filter.attribute.ItemAttributeType;
import dev.shadowsoffire.apotheosis.affix.AffixHelper;
import dev.shadowsoffire.apotheosis.loot.LootCategory;
import dev.shadowsoffire.apotheosis.loot.RarityRegistry;
import dev.shadowsoffire.placebo.reload.DynamicHolder;
import io.netty.buffer.ByteBuf;
import java.util.List;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import plus.dragons.createenchantmentindustry.common.CEICommon;
import plus.dragons.createenchantmentindustry.integration.apotheosis.common.processing.affix.blazeComposer.template.AffixTemplateDisplay;
import plus.dragons.createenchantmentindustry.integration.apotheosis.common.registry.CEIAXItemAttributes;

public record AffixRarityAttribute(ResourceLocation rarityId) implements ItemAttribute {
    public static final MapCodec<AffixRarityAttribute> CODEC = ResourceLocation.CODEC
            .xmap(AffixRarityAttribute::new, AffixRarityAttribute::rarityId)
            .fieldOf("rarity");
    public static final StreamCodec<ByteBuf, AffixRarityAttribute> STREAM_CODEC = ResourceLocation.STREAM_CODEC
            .map(AffixRarityAttribute::new, AffixRarityAttribute::rarityId);

    private static ResourceLocation equipmentRarity(ItemStack stack) {
        var rarity = AffixHelper.getRarity(stack);
        return rarity.isBound() && !LootCategory.forItem(stack).isNone() ? rarity.getId() : DynamicHolder.EMPTY;
    }

    @Override
    public boolean appliesTo(ItemStack stack, Level world) {
        return !rarityId.equals(DynamicHolder.EMPTY) && rarityId.equals(equipmentRarity(stack));
    }

    @Override
    public ItemAttributeType getType() {
        return CEIAXItemAttributes.AFFIX_RARITY.value();
    }

    @Override
    public String getTranslationKey() {
        return CEICommon.ID + ".affix_rarity";
    }

    @Override
    public Object[] getTranslationParameters() {
        return new Object[] { AffixTemplateDisplay.rarityName(RarityRegistry.INSTANCE.holder(rarityId)) };
    }

    public static class Type implements ItemAttributeType {
        @Override
        public @NotNull ItemAttribute createAttribute() {
            return new AffixRarityAttribute(DynamicHolder.EMPTY);
        }

        @Override
        public List<ItemAttribute> getAllAttributes(ItemStack stack, Level level) {
            ResourceLocation rarity = equipmentRarity(stack);
            return rarity.equals(DynamicHolder.EMPTY) ? List.of() : List.of(new AffixRarityAttribute(rarity));
        }

        @Override
        public MapCodec<? extends ItemAttribute> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<? super RegistryFriendlyByteBuf, ? extends ItemAttribute> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
