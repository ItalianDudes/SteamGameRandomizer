package it.italiandudes.steam_game_randomizer;

import it.italiandudes.idl.common.Logger;
import it.italiandudes.steam_game_randomizer.utils.Defs;
import it.italiandudes.steam_game_randomizer.utils.Randomizer;
import it.italiandudes.steam_game_randomizer.utils.Settings;
import it.italiandudes.steam_game_randomizer.utils.SteamDirectoryHandler;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public final class SteamGameRandomizer {

    // Main Method
    public static void main(String[] args) {
        // Start Logger
        try {
            Logger.init();
        } catch (IOException e) {
            System.err.println("Si e' verificato un errore durante l'avvio del logger.");
            System.exit(-1);
        }

        // Load Settings
        Settings.loadSettingsFile();

        // Get Game List
        Logger.log("Loading game list, please wait...");
        final @NotNull ArrayList<@NotNull File> gameInstallationDirs = SteamDirectoryHandler.getSteamGameInstallationPathList();
        if (gameInstallationDirs.isEmpty()) {
            Logger.log("Every path provided in the settings.json file are invalid, please check that the directories provided exists and that reach a valid steam directories.");
            Logger.close();
            System.exit(0);
        }
        ArrayList<@NotNull String> gameList = SteamDirectoryHandler.getGameListFromGameInstallationPathList(gameInstallationDirs);
        if (gameList.isEmpty()) {
            Logger.log("Every path provided in the settings.json doesn't have any game directories.");
            Logger.close();
            System.exit(0);
        }

        if (Settings.getSettings().getBoolean(Defs.SettingsKeys.SHOW_GAME_LIST)) {
            Logger.log("Game List:");
            for (String game : gameList) {
                Logger.log("- " + game);
            }
        }
        Logger.log("Type anything to randomize a game, type \"exit\" to close the program.");

        Scanner scanner = new Scanner(System.in);
        while (true) {
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) break;
            Logger.log("Randomized Game: " + gameList.get(Randomizer.randomBetween(0, gameList.size())));
        }
        Logger.close();
    }

}
