package com.majruszsdifficulty;

import com.majruszlibrary.modhelper.DataNeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod( MajruszsDifficulty.MOD_ID )
public class Initializer {
    public Initializer( IEventBus modEventBus ) {
        DataNeoForge.EVENT_BUSES.put( MajruszsDifficulty.MOD_ID, modEventBus );
        MajruszsDifficulty.HELPER.register();

    }
}
