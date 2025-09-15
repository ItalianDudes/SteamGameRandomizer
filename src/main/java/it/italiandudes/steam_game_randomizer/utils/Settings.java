package it.italiandudes.steam_game_randomizer.utils;

import it.italiandudes.idl.common.JSONManager;
import it.italiandudes.idl.common.JarHandler;
import it.italiandudes.idl.common.Logger;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.IOException;

public final class Settings {

    // Settings
    private static JSONObject SETTINGS = null;

    // Settings Loader
    public static void loadSettingsFile() {
        File settingsFile = new File(new File(Defs.JAR_POSITION).getParent() + File.separator + Defs.Resources.JSON.SETTINGS);
        if (!settingsFile.exists() || !settingsFile.isFile()) {
            try {
                JarHandler.copyFileFromJar(new File(Defs.JAR_POSITION), Defs.Resources.JSON.DEFAULT_JSON_SETTINGS, settingsFile, true);
            } catch (IOException e) {
                Logger.log(e);
                return;
            }
        }
        try {
            SETTINGS = JSONManager.readJSON(settingsFile);
            fixJSONSettings();
        } catch (IOException | JSONException e) {
            Logger.log(e);
        }
    }

    // Settings Checker
    private static void fixJSONSettings() throws JSONException, IOException {
        try {
            SETTINGS.getJSONArray(Defs.SettingsKeys.STEAM_GAME_PATHS);
        } catch (JSONException e) {
            SETTINGS.remove(Defs.SettingsKeys.STEAM_GAME_PATHS);
            SETTINGS.put(Defs.SettingsKeys.STEAM_GAME_PATHS, new JSONArray());
        }
        try {
            SETTINGS.getJSONArray(Defs.SettingsKeys.STEAM_GAME_EXCLUSIONS);
        } catch (JSONException e) {
            SETTINGS.remove(Defs.SettingsKeys.STEAM_GAME_EXCLUSIONS);
            SETTINGS.put(Defs.SettingsKeys.STEAM_GAME_EXCLUSIONS, new JSONArray());
        }
        try {
            SETTINGS.getBoolean(Defs.SettingsKeys.SHOW_GAME_LIST);
        } catch (JSONException e) {
            SETTINGS.remove(Defs.SettingsKeys.SHOW_GAME_LIST);
            SETTINGS.put(Defs.SettingsKeys.SHOW_GAME_LIST, true);
        }
        try {
            SETTINGS.getJSONArray(Defs.SettingsKeys.EXTERNAL_NON_STEAM_GAMES);
        } catch (JSONException e) {
            SETTINGS.remove(Defs.SettingsKeys.EXTERNAL_NON_STEAM_GAMES);
            SETTINGS.put(Defs.SettingsKeys.EXTERNAL_NON_STEAM_GAMES, new JSONArray());
        }
        writeJSONSettings();
    }

    // Settings Writer
    public static void writeJSONSettings() throws IOException {
        JSONManager.writeJSON(SETTINGS, new File(new File(Defs.JAR_POSITION).getParent() + File.separator + Defs.Resources.JSON.SETTINGS));
    }

    // Settings Getter
    @NotNull
    public static JSONObject getSettings() {
        return SETTINGS;
    }
}
