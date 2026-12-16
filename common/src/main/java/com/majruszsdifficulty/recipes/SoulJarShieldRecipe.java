package com.majruszsdifficulty.recipes;

import com.majruszlibrary.data.Serializables;
import com.majruszsdifficulty.MajruszsDifficulty;
import com.majruszsdifficulty.items.SoulJar;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.minecraft.world.level.Level;

import java.util.function.Supplier;

public class SoulJarShieldRecipe extends CustomRecipe {
    public static Supplier< RecipeSerializer< ? > > create() {
        return ()->new SimpleCraftingRecipeSerializer<>( SoulJarShieldRecipe::new );
    }

    public SoulJarShieldRecipe( CraftingBookCategory category ) {
        super( category );
    }

    @Override
    public boolean matches( CraftingInput input, Level level ) {
        RecipeData recipeData = SoulJarShieldRecipe.convert( input );

        return !recipeData.shield.isEmpty() && !recipeData.soulJar.isEmpty();
    }

    @Override
    public ItemStack assemble( CraftingInput input, HolderLookup.Provider registries ) {
        RecipeData recipeData = SoulJarShieldRecipe.convert( input );
        ItemStack shield = recipeData.shield.copy();
        CustomData.update( DataComponents.CUSTOM_DATA, shield, tag->Serializables.write( SoulJar.BonusInfo.read( recipeData.soulJar ), tag ) );

        return shield;
    }

    @Override
    public boolean canCraftInDimensions( int width, int height ) {
        return width * height >= 2;
    }

    @Override
    public RecipeSerializer< ? > getSerializer() {
        return MajruszsDifficulty.SOUL_JAR_SHIELD_RECIPE.get();
    }

    private static RecipeData convert( CraftingInput input ) {
        ItemStack soulJar = ItemStack.EMPTY;
        ItemStack shield = ItemStack.EMPTY;
        for( int i = 0; i < input.size(); ++i ) {
            ItemStack itemStack = input.getItem( i );
            if( itemStack.isEmpty() ) {
                continue;
            }

            if( itemStack.getItem() instanceof SoulJar && soulJar.isEmpty() ) {
                soulJar = itemStack;
            } else if( itemStack.getItem() instanceof ShieldItem && shield.isEmpty() ) {
                shield = itemStack;
            } else {
                return new RecipeData( ItemStack.EMPTY, ItemStack.EMPTY );
            }
        }

        return new RecipeData( soulJar, shield );
    }

    record RecipeData( ItemStack soulJar, ItemStack shield ) {}
}
