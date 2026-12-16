package com.majruszsdifficulty.loot;

import com.majruszsdifficulty.MajruszsDifficulty;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.List;

public class CurseRandomly extends LootItemConditionalFunction {
    public static final MapCodec< CurseRandomly > CODEC = RecordCodecBuilder.mapCodec(
            instance->commonFields( instance ).apply( instance, CurseRandomly::new )
    );

    public static LootItemFunctionType< CurseRandomly > create() {
        return new LootItemFunctionType<>( CODEC );
    }

    public CurseRandomly( List< LootItemCondition > conditions ) {
        super( conditions );
    }

    @Override
    @SuppressWarnings( "unchecked" )
    public LootItemFunctionType< ? extends LootItemConditionalFunction > getType() {
        return ( LootItemFunctionType< ? extends LootItemConditionalFunction > )MajruszsDifficulty.CURSE_RANDOMLY_LOOT_FUNCTION.get();
    }

    @Override
    public ItemStack run( ItemStack itemStack, LootContext context ) {
        List< Holder.Reference< Enchantment > > curses = this.generateCurses( itemStack, context );
        if( !curses.isEmpty() ) {
            itemStack = CurseRandomly.enchantItem( itemStack, context.getRandom(), curses );
        }
        List< Holder.Reference< Enchantment > > enchantments = this.generateEnchantments( itemStack, context );
        if( !enchantments.isEmpty() ) {
            itemStack = CurseRandomly.enchantItem( itemStack, context.getRandom(), enchantments );
        }

        return itemStack;
    }

    private List< Holder.Reference< Enchantment > > generateCurses( ItemStack itemStack, LootContext context ) {
        return context.getLevel().registryAccess().registryOrThrow( Registries.ENCHANTMENT ).holders()
                .filter( holder->holder.is( EnchantmentTags.CURSE ) )
                .filter( holder->holder.is( EnchantmentTags.IN_ENCHANTING_TABLE ) || holder.is( EnchantmentTags.ON_RANDOM_LOOT ) )
                .filter( holder->holder.value().canEnchant( itemStack ) )
                .toList();
    }

    private List< Holder.Reference< Enchantment > > generateEnchantments( ItemStack itemStack, LootContext context ) {
        return context.getLevel().registryAccess().registryOrThrow( Registries.ENCHANTMENT ).holders()
                .filter( holder->!holder.is( EnchantmentTags.CURSE ) )
                .filter( holder->holder.is( EnchantmentTags.IN_ENCHANTING_TABLE ) )
                .filter( holder->holder.value().canEnchant( itemStack ) )
                .toList();
    }

    private static ItemStack enchantItem( ItemStack itemStack, RandomSource randomSource, List< Holder.Reference< Enchantment > > enchantments ) {
        Holder.Reference< Enchantment > enchantment = enchantments.get( randomSource.nextInt( enchantments.size() ) );
        int level = Mth.nextInt( randomSource, enchantment.value().getMinLevel(), enchantment.value().getMaxLevel() );
        if( itemStack.is( Items.BOOK ) ) {
            itemStack = new ItemStack( Items.ENCHANTED_BOOK );
        }
        itemStack.enchant( enchantment, level );

        return itemStack;
    }
}
