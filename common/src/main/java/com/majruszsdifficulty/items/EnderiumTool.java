package com.majruszsdifficulty.items;

import net.minecraft.world.item.*;

public class EnderiumTool {
    public static class Axe extends AxeItem {
        public Axe() {
            super( CustomItemTier.ENDERIUM, new Properties().rarity( Rarity.UNCOMMON ).fireResistant().attributes( AxeItem.createAttributes( CustomItemTier.ENDERIUM, 6.0f, -3.1f ) ) );
        }
    }

    public static class Hoe extends HoeItem {
        public Hoe() {
            super( CustomItemTier.ENDERIUM, new Properties().rarity( Rarity.UNCOMMON ).fireResistant().attributes( HoeItem.createAttributes( CustomItemTier.ENDERIUM, -5.0f, 0.0f ) ) );
        }

        // TODO: till 3x3 area
    }

    public static class Pickaxe extends PickaxeItem {
        public Pickaxe() {
            super( CustomItemTier.ENDERIUM, new Properties().rarity( Rarity.UNCOMMON ).fireResistant().attributes( PickaxeItem.createAttributes( CustomItemTier.ENDERIUM, 1.0f, -2.8f ) ) );
        }
    }

    public static class Shovel extends ShovelItem {
        public Shovel() {
            super( CustomItemTier.ENDERIUM, new Properties().rarity( Rarity.UNCOMMON ).fireResistant().attributes( ShovelItem.createAttributes( CustomItemTier.ENDERIUM, 1.5f, -3.0f ) ) );
        }
    }

    public static class Sword extends SwordItem {
        public Sword() {
            super( CustomItemTier.ENDERIUM, new Properties().rarity( Rarity.UNCOMMON ).fireResistant().attributes( SwordItem.createAttributes( CustomItemTier.ENDERIUM, 4, -2.6f ) ) );
        }
    }
}
