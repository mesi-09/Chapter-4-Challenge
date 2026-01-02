package com.mycompany.personaldiarymanager.gui;

import com.mycompany.personaldiarymanager.utils.FileUtils;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.web.HTMLEditor;

import java.io.IOException;

public class EntryEditorController {

    @FXML
    private TextField titleField;

    @FXML
    private HTMLEditor htmlEditor;

    @FXML
    private void handleSave() {
        String title = titleField.getText();
        String content = htmlEditor.getHtmlText();

        if (title.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Title is missing");
            alert.setContentText("Please enter a title for your entry.");
            alert.showAndWait();
            return;
        }

        try {
            FileUtils.saveEntry(title, content);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Entry Saved");
            alert.setContentText("Your diary entry has been saved successfully.");
            alert.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Could not save entry");
            alert.setContentText("An error occurred while saving the entry: " + e.getMessage());
            alert.showAndWait();
        }
    }
}
