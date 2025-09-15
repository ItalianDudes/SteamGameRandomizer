package it.italiandudes.steam_game_randomizer.utils;

import org.apache.commons.io.filefilter.IOFileFilter;

import java.io.File;

public final class ExecutableFileFilter implements IOFileFilter {
    @Override
    public boolean accept(File file) {
        if (!file.isFile()) return false;

        String name = file.getName();
        int dotIndex = name.lastIndexOf('.');

        // .exe oppure nessuna estensione
        return name.endsWith(".exe") || dotIndex == -1;
    }

    @Override
    public boolean accept(File dir, String name) {
        return accept(new File(dir, name));
    }
}
