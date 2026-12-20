package com.majruszsdifficulty.loot;

import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;

import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Stream;

public class LootFabric implements ILootPlatform {
    private static final Field POOLS_FIELD = findPoolsField();

    @Override
    @SuppressWarnings( "unchecked" )
    public Stream< LootPool > getLootPools( LootTable lootTable ) {
        try {
            return ( ( List< LootPool > )POOLS_FIELD.get( lootTable ) ).stream();
        } catch( IllegalAccessException exception ) {
            return Stream.empty();
        }
    }

    private static Field findPoolsField() {
        for( Field field : LootTable.class.getDeclaredFields() ) {
            if( List.class.isAssignableFrom( field.getType() ) ) {
                field.setAccessible( true );
                return field;
            }
        }
        throw new IllegalStateException( "Could not find pools field in LootTable" );
    }
}
