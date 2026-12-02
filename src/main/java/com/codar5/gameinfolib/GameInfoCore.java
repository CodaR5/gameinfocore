package com.codar5.gameinfolib;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class GameInfoCore {
    public static final String MOD_ID = "gameinfocore";
    public static final String VERSION = "26.4.1.alpha";
    public static final Logger LOGGER = LoggerFactory.getLogger("GameInfoCore");

    private GameInfoCore() {
    }

    public static void init() {
        LOGGER.info("GameInfoCore {} loaded", VERSION);
    }
}