package it.italiandudes.steam_game_randomizer.utils;

import it.italiandudes.steam_game_randomizer.SteamGameRandomizer;

import java.io.File;
import java.net.URISyntaxException;

public final class Defs {

    // Jar App Position
    public static final String JAR_POSITION;
    static {
        try {
            JAR_POSITION = new File(SteamGameRandomizer.class.getProtectionDomain().getCodeSource().getLocation().toURI()).getAbsolutePath();
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    // JSON Settings
    public static final class SettingsKeys {
        public static final String STEAM_GAME_PATHS = "steam_game_paths";
        public static final String STEAM_GAME_EXCLUSIONS = "steam_game_exclusions";
        public static final String SHOW_GAME_LIST = "show_game_list";
        public static final String EXTERNAL_NON_STEAM_GAMES = "external_non_steam_games";
    }

    // Resources Location
    public static final class Resources {

        // Project Resources Root
        public static final String PROJECT_RESOURCES_ROOT = "/it/italiandudes/steam_game_randomizer/resources/";

        // JSON
        public static final class JSON {
            public static final String SETTINGS = "settings.json";
            public static final String DEFAULT_JSON_SETTINGS = PROJECT_RESOURCES_ROOT + "json/" + SETTINGS;
        }
    }
}
