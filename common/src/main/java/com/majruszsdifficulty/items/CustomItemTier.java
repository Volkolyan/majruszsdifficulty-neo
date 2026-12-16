package com.majruszsdifficulty.items;

import com.majruszsdifficulty.MajruszsDifficulty;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

public enum CustomItemTier implements Tier {
    WITHER( 360, BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 15, 5.0f, 3.0f, ()->Ingredient.of( MajruszsDifficulty.CERBERUS_FANG_ITEM.get() ) ),
    ENDERIUM( 2137, BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 15, 10.0f, 5.0f, ()->Ingredient.of( MajruszsDifficulty.ENDERIUM_INGOT_ITEM.get() ) );

    final int maxUses, enchantability;
    final TagKey< Block > incorrectBlocks;
    final float efficiency, attackDamage;
    final Supplier< Ingredient > repairMaterial;

    CustomItemTier( int uses, TagKey< Block > incorrectBlocks, int enchantability, float efficiency, float damage, Supplier< Ingredient > material ) {
        this.maxUses = uses;
        this.incorrectBlocks = incorrectBlocks;
        this.enchantability = enchantability;
        this.efficiency = efficiency;
        this.attackDamage = damage;
        this.repairMaterial = material;
    }

    @Override
    public int getUses() {
        return this.maxUses;
    }

    @Override
    public float getSpeed() {
        return this.efficiency;
    }

    @Override
    public float getAttackDamageBonus() {
        return this.attackDamage;
    }

    @Override
    public TagKey< Block > getIncorrectBlocksForDrops() {
        return this.incorrectBlocks;
    }

    @Override
    public int getEnchantmentValue() {
        return this.enchantability;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return this.repairMaterial.get();
    }
}
