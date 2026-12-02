package com.codar5.gameinfolib;

import net.fabricmc.api.ModInitializer;

public class GameInfoCoreInit implements ModInitializer {
    @Override
    public void onInitialize() {
        GameInfoCore.init();
    }
}