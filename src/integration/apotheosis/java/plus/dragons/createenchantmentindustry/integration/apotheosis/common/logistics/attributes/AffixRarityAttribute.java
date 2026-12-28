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

import com.simibubi.create.content.logistics.item.filter.attribute.ItemAttribute;
import com.simibubi.create.content.logistics.item.filter.attribute.ItemAttributeType;
import dev.shadowsoffire.apotheosis.adventure.affix.AffixHelper;
import dev.shadowsoffire.apotheosis.adventure.loot.LootCategory;
import dev.shadowsoffire.apotheosis.adventure.loot.RarityRegistry;
import dev.shadowsoffire.placebo.reload.DynamicHolder;
import java.util.List;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import plus.dragons.createenchantmentindustry.integration.apotheosis.common.processing.affix.blazeComposer.template.AffixTemplateDisplay;
import plus.dragons.createenchantmentindustry.integration.apotheosis.common.registry.CEIAXItemAttributes;
import plus.dragons.createenchantmentindustry.integration.apothic_enchanting.common.CEIACommon;

public final class AffixRarityAttribute implements ItemAttribute {
    private ResourceLocation rarityId;

    public AffixRarityAttribute(ResourceLocation rarityId) {
        this.rarityId = rarityId;
    }

    @Override
    public void save(CompoundTag nbt) {
        nbt.putString("rarity", rarityId.toString());
    }

    @Override
    public void load(CompoundTag nbt) {
        ResourceLocation parsed = ResourceLocation.tryParse(nbt.getString("rarity"));
        rarityId = parsed == null ? DynamicHolder.EMPTY : parsed;
    }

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
        return CEIAXItemAttributes.AFFIX_RARITY.get();
    }

    @Override
    public String getTranslationKey() {
        return CEIACommon.ID + ".affix_rarity";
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
    }
}
