package it.italiandudes.steam_game_randomizer.utils;

import it.italiandudes.idl.common.InfoFlags;
import it.italiandudes.idl.common.Logger;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.TrueFileFilter;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public final class SteamDirectoryHandler {

    @NotNull
    public static ArrayList<@NotNull File> getSteamGameInstallationPathList() {
        JSONArray steamGameInstallationPathArray = Settings.getSettings().getJSONArray(Defs.SettingsKeys.STEAM_GAME_PATHS);
        if (steamGameInstallationPathArray == null || steamGameInstallationPathArray.isEmpty()) {
            Logger.log("There aren't any steam game paths in settings.json, please fill the settings files with every steam directory that contains game installations. The provided directory must be for example \"C:/Program Files (x86)/Steam\"", new InfoFlags(true));
            Logger.close();
            System.exit(0);
        }

        ArrayList<File> steamGameInstallationPathList = new ArrayList<>();
        for (int i = 0; i < steamGameInstallationPathArray.length(); i++) {
            String steamGameInstallationPath = steamGameInstallationPathArray.getString(i);
            File dirPointer = new File(new File(steamGameInstallationPath).getAbsolutePath() + File.separator + "steamapps" + File.separator + "common");
            if (dirPointer.exists() && dirPointer.isDirectory()) steamGameInstallationPathList.add(dirPointer);
            else {
                Logger.log("The provided path \"" + steamGameInstallationPath + "\" doesn't reach a valid steam game installation directory, please check that the directory provided exists and the path it's correct.", new InfoFlags(true, false));
            }
        }
        return steamGameInstallationPathList;
    }
    @NotNull
    public static ArrayList<@NotNull String> getGameListFromGameInstallationPathList(@NotNull final ArrayList<@NotNull File> gameInstallationPathList) {
        ArrayList<@NotNull String> gameDirs = new ArrayList<>();
        for (File steamCommonDir : gameInstallationPathList) {
            File[] inCommonDirectories = steamCommonDir.listFiles((file) -> {
                try {
                    if (!file.isDirectory() || FileUtils.isEmptyDirectory(file)) return false;
                    return !FileUtils.listFiles(file, new ExecutableFileFilter(), TrueFileFilter.INSTANCE).isEmpty();
                } catch (IOException e) {
                    return false;
                }
            });
            if (inCommonDirectories != null && inCommonDirectories.length > 0) gameDirs.addAll(Arrays.stream(inCommonDirectories).map(File::getName).toList());
        }

        JSONArray gameExclusionArray = Settings.getSettings().getJSONArray(Defs.SettingsKeys.STEAM_GAME_EXCLUSIONS);
        if (gameExclusionArray != null && !gameExclusionArray.isEmpty()) {
            for (int i = 0; i < gameExclusionArray.length(); i++) {
                String gameExclusion = gameExclusionArray.getString(i);
                gameDirs.remove(gameExclusion);
            }
        }

        JSONArray externalNonSteamGamesArray = Settings.getSettings().getJSONArray(Defs.SettingsKeys.EXTERNAL_NON_STEAM_GAMES);
        if (externalNonSteamGamesArray != null && !externalNonSteamGamesArray.isEmpty()) {
            for (int i = 0; i < externalNonSteamGamesArray.length(); i++) {
                String nonSteamGameName = externalNonSteamGamesArray.getString(i);
                gameDirs.add(nonSteamGameName);
            }
        }

        return new ArrayList<@NotNull String>(gameDirs.stream().distinct().toList());
    }
}
