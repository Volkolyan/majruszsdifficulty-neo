package com.majruszsdifficulty.items;

import com.majruszlibrary.registry.RegistryGroup;
import com.majruszsdifficulty.MajruszsDifficulty;
import net.minecraft.core.Holder;
import com.majruszlibrary.registry.RegistryObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class CustomArmorMaterial {
    private static final RegistryGroup<ArmorMaterial> GROUP = MajruszsDifficulty.HELPER.create(BuiltInRegistries.ARMOR_MATERIAL);

    public static final RegistryObject<ArmorMaterial> TATTERED = register(
            "tattered",
            Map.of(
                    ArmorItem.Type.BOOTS, 1,
                    ArmorItem.Type.LEGGINGS, 2,
                    ArmorItem.Type.CHESTPLATE, 3,
                    ArmorItem.Type.HELMET, 1
            ),
            15,
            SoundEvents.ARMOR_EQUIP_LEATHER,
            0.0f,
            0.0f,
            () -> Ingredient.of(MajruszsDifficulty.CLOTH_ITEM.get())
    );

    public static final RegistryObject<ArmorMaterial> ENDERIUM = register(
            "enderium",
            Map.of(
                    ArmorItem.Type.BOOTS, 4,
                    ArmorItem.Type.LEGGINGS, 6,
                    ArmorItem.Type.CHESTPLATE, 8,
                    ArmorItem.Type.HELMET, 4
            ),
            15,
            SoundEvents.ARMOR_EQUIP_NETHERITE,
            4.0f,
            0.1f,
            () -> Ingredient.of(MajruszsDifficulty.ENDERIUM_INGOT_ITEM.get())
    );

    private static RegistryObject<ArmorMaterial> register(String name, Map<ArmorItem.Type, Integer> defense, int enchantmentValue,
                                                          Holder<SoundEvent> equipSound, float toughness, float knockbackResistance, Supplier<Ingredient> repairIngredient
    ) {
        EnumMap<ArmorItem.Type, Integer> defenseMap = new EnumMap<>(ArmorItem.Type.class);
        defenseMap.putAll(defense);
        List<ArmorMaterial.Layer> layers = List.of(new ArmorMaterial.Layer(MajruszsDifficulty.HELPER.getLocation(name)));
        return GROUP.create(name, () -> new ArmorMaterial(defenseMap, enchantmentValue, equipSound, repairIngredient, layers, toughness, knockbackResistance));
    }
}