
package com.unpri.charactermanager.controller;

import java.util.Optional;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CharacterController {

    // ==========================================
    // MODEL
    // ==========================================

    private final CharacterManager characterManager =
            new CharacterManager();

    // ==========================================
    // KOMPONEN VIEW / FXML
    // ==========================================

    @FXML
    private TextField nameField;

    @FXML
    private TextField levelField;

    @FXML
    private ComboBox<CharacterType> typeComboBox;

    @FXML
    private Label totalLabel;

    @FXML
    private Label averageLabel;

    @FXML
    private Label warriorCountLabel;

    @FXML
    private Label mageCountLabel;

    @FXML
    private Label archerCountLabel;

    @FXML
    private Label healerCountLabel;

    @FXML
    private Label highestLevelLabel;

    @FXML
    private Label statusLabel;

    // FXML menggunakan VBox, bukan ListView
    @FXML
    private VBox characterList;

    // ==========================================
    // INITIALIZE
    // ==========================================

    @FXML
    public void initialize() {

        typeComboBox.setItems(
                FXCollections.observableArrayList(
                        CharacterType.values()
                )
        );

        updateDisplay();

        statusLabel.setText("Aplikasi siap digunakan.");
    }

    // ==========================================
    // HANDLE SAVE
    // ==========================================

    @FXML
    private void handleSave() {

        try {

            String name = nameField.getText().trim();
            String levelText = levelField.getText().trim();
            CharacterType type = typeComboBox.getValue();

            if (name.isEmpty()) {
                showAlert(
                        Alert.AlertType.WARNING,
                        "Input Tidak Lengkap",
                        "Nama karakter harus diisi."
                );
                nameField.requestFocus();
                return;
            }

            if (levelText.isEmpty()) {
                showAlert(
                        Alert.AlertType.WARNING,
                        "Input Tidak Lengkap",
                        "Level karakter harus diisi."
                );
                levelField.requestFocus();
                return;
            }

            if (type == null) {
                showAlert(
                        Alert.AlertType.WARNING,
                        "Input Tidak Lengkap",
                        "Silakan pilih tipe karakter."
                );
                typeComboBox.requestFocus();
                return;
            }

            int level = Integer.parseInt(levelText);

            Character character =
                    new Character(name, type, level);

            characterManager.addCharacter(character);

            updateDisplay();
            clearForm();

            statusLabel.setText(
                    "Karakter " + name + " berhasil ditambahkan."
            );

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Karakter berhasil ditambahkan!"
            );

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Level Tidak Valid",
                    "Level harus berupa angka."
            );

        } catch (IllegalArgumentException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Data Tidak Valid",
                    e.getMessage()
            );

        } catch (Exception e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Terjadi Kesalahan",
                    e.getMessage()
            );
        }
    }

    // ==========================================
    // HANDLE RESET
    // ==========================================

    @FXML
    private void handleReset() {

        clearForm();

        statusLabel.setText(
                "Form berhasil dibersihkan."
        );
    }

    // ==========================================
    // CLEAR FORM
    // ==========================================

    private void clearForm() {

        nameField.clear();
        levelField.clear();
        typeComboBox.getSelectionModel().clearSelection();

        nameField.requestFocus();
    }

    // ==========================================
    // UPDATE DISPLAY
    // ==========================================

    private void updateDisplay() {

        updateCharacterList();
        updateStatistics();
    }

    // ==========================================
    // UPDATE CHARACTER LIST
    // ==========================================

    private void updateCharacterList() {

        characterList.getChildren().clear();

        for (Character character :
                characterManager.getAllCharacters()) {

            Label characterLabel = new Label(
                    character.getDisplayInfo()
            );

            characterLabel.setStyle(
                    "-fx-font-size: 14px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: #263449;"
            );

            ButtonType unused = null;

            javafx.scene.control.Button deleteButton =
                    new javafx.scene.control.Button("Hapus");

            deleteButton.setStyle(
                    "-fx-background-color: #E74C3C;"
                    + "-fx-text-fill: white;"
                    + "-fx-background-radius: 6;"
                    + "-fx-cursor: hand;"
            );

            deleteButton.setOnAction(event ->
                    deleteCharacter(character)
            );

            HBox characterRow = new HBox(
                    10,
                    characterLabel,
                    deleteButton
            );

            characterRow.setAlignment(Pos.CENTER_LEFT);
            characterRow.setStyle(
                    "-fx-background-color: white;"
                    + "-fx-padding: 12;"
                    + "-fx-background-radius: 8;"
            );

            characterLabel.setMaxWidth(Double.MAX_VALUE);
            HBox.setHgrow(
                    characterLabel,
                    javafx.scene.layout.Priority.ALWAYS
            );

            characterList.getChildren().add(characterRow);
        }

        if (characterManager.getTotalCharacters() == 0) {

            Label emptyLabel = new Label(
                    "Belum ada karakter. Silakan tambahkan karakter."
            );

            emptyLabel.setStyle(
                    "-fx-text-fill: #7F8C9A;"
                    + "-fx-font-size: 13px;"
            );

            characterList.getChildren().add(emptyLabel);
        }
    }

    // ==========================================
    // DELETE CHARACTER
    // ==========================================

    private void deleteCharacter(Character character) {

        Alert confirmation = new Alert(
                Alert.AlertType.CONFIRMATION
        );

        confirmation.setTitle("Konfirmasi Hapus");
        confirmation.setHeaderText("Hapus Karakter");

        confirmation.setContentText(
                "Apakah Anda yakin ingin menghapus karakter "
                + character.getName() + "?"
        );

        Optional<ButtonType> result =
                confirmation.showAndWait();

        if (result.isPresent()
                && result.get() == ButtonType.OK) {

            boolean removed =
                    characterManager.removeCharacter(
                            character.getName()
                    );

            if (removed) {

                updateDisplay();

                statusLabel.setText(
                        "Karakter "
                        + character.getName()
                        + " berhasil dihapus."
                );
            }
        }
    }

    // ==========================================
    // UPDATE STATISTICS
    // ==========================================

    private void updateStatistics() {

        totalLabel.setText(
                String.valueOf(
                        characterManager.getTotalCharacters()
                )
        );

        averageLabel.setText(
                String.format(
                        "%.2f",
                        characterManager.getAverageLevel()
                )
        );

        warriorCountLabel.setText(
                String.valueOf(
                        characterManager.getCharacterCountByType(
                                CharacterType.WARRIOR
                        )
                )
        );

        mageCountLabel.setText(
                String.valueOf(
                        characterManager.getCharacterCountByType(
                                CharacterType.MAGE
                        )
                )
        );

        archerCountLabel.setText(
                String.valueOf(
                        characterManager.getCharacterCountByType(
                                CharacterType.ARCHER
                        )
                )
        );

        healerCountLabel.setText(
                String.valueOf(
                        characterManager.getCharacterCountByType(
                                CharacterType.HEALER
                        )
                )
        );

        Character highest =
                characterManager.getHighestLevelCharacter();

        if (highest != null) {

            highestLevelLabel.setText(
                    highest.getName()
                    + " (Level "
                    + highest.getLevel()
                    + ")"
            );

        } else {

            highestLevelLabel.setText("-");

        }
    }

    // ==========================================
    // SHOW ALERT
    // ==========================================

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message
    ) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
