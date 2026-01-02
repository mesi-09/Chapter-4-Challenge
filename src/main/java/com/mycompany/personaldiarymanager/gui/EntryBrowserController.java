package com.mycompany.personaldiarymanager.gui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;

public class EntryBrowserController {

    @FXML
    private TextField searchField;

    @FXML
    private ListView<String> entryListView;

    private MainDashboardController mainDashboardController;

    private ObservableList<String> entryTitles;
    private FilteredList<String> filteredData;

    public void setMainDashboardController(MainDashboardController mainDashboardController) {
        this.mainDashboardController = mainDashboardController;
    }

    @FXML
    public void initialize() {
        loadEntries();
        filteredData = new FilteredList<>(entryTitles, p -> true);
        entryListView.setItems(filteredData);

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredData.setPredicate(entry -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (entry.toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        entryListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                mainDashboardController.showEntryViewer(newValue);
            }
        });
    }

    private void loadEntries() {
        try {
            entryTitles = FXCollections.observableArrayList(
                Files.list(Paths.get("data"))
                    .map(path -> path.getFileName().toString().replace(".html", ""))
                    .collect(Collectors.toList())
            );
        } catch (IOException e) {
            e.printStackTrace();
            entryTitles = FXCollections.observableArrayList();
        }
    }
}
