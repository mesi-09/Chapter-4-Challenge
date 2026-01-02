package com.mycompany.personaldiarymanager.gui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainDashboardController {

    @FXML
    private BorderPane mainPane;

    @FXML
    private ToggleButton themeToggle;

    @FXML
    private void handleNewEntry() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("EntryEditor.fxml"));
            Stage stage = new Stage();
            stage.setTitle("New Diary Entry");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleBrowseEntries() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("EntryBrowser.fxml"));
            Parent root = loader.load();
            EntryBrowserController controller = loader.getController();
            controller.setMainDashboardController(this);
            mainPane.setCenter(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleThemeToggle() {
        Scene scene = mainPane.getScene();
        scene.getStylesheets().clear();
        if (themeToggle.isSelected()) {
            scene.getStylesheets().add(getClass().getResource("css/dark-theme.css").toExternalForm());
            themeToggle.setText("Light Mode");
        } else {
            scene.getStylesheets().add(getClass().getResource("css/light-theme.css").toExternalForm());
            themeToggle.setText("Dark Mode");
        }
    }

    public void showEntryViewer(String entryTitle) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("EntryViewer.fxml"));
            Parent root = loader.load();
            EntryViewerController controller = loader.getController();
            controller.loadEntry(entryTitle);
            mainPane.setCenter(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
