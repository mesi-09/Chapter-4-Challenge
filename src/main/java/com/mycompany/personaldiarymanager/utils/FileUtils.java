package com.mycompany.personaldiarymanager.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUtils {

    private static final String DATA_DIRECTORY = "data";

    public static void saveEntry(String title, String content) throws IOException {
        Path filePath = Paths.get(DATA_DIRECTORY, title + ".html");
        Files.writeString(filePath, content);
    }
}
