package com.mycompany.personaldiarymanager.gui;

import javafx.fxml.FXML;
import javafx.scene.web.WebView;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class EntryViewerController {

    @FXML
    private WebView webView;

    public void loadEntry(String entryTitle) {
        try {
            Path entryPath = Paths.get("data", entryTitle + ".html");
            String content = Files.readString(entryPath);
            webView.getEngine().loadContent(content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
