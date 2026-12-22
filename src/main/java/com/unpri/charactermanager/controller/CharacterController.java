
package com.unpri.charactermanager.controller;

import java.util.List;
import java.util.Optional;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class CharacterController {

    private final CharacterManager characterManager =
            new CharacterManager();

    private Character selectedCharacter;

    @FXML private TextField nameField;
    @FXML private TextField levelField;
    @FXML private ComboBox<CharacterType> typeComboBox;
    @FXML private ComboBox<String> filterCombo;
    @FXML private Label nameCounter;
    @FXML private Button saveButton;
    @FXML private Button deleteButton;
    @FXML private VBox characterList;
    @FXML private Label headerCountLabel;
    @FXML private Label totalLabel;
    @FXML private Label averageLabel;
    @FXML private Label warriorCountLabel;
    @FXML private Label mageCountLabel;
    @FXML private Label archerCountLabel;
    @FXML private Label healerCountLabel;
    @FXML private Label highestLevelLabel;
    @FXML private Label statusLabel;

    // INITIALIZE

    @FXML
    public void initialize() {

        typeComboBox.setItems(
            FXCollections.observableArrayList(
                CharacterType.values()
            )
        );

        filterCombo.setItems(
            FXCollections.observableArrayList(
                "Semua Role",
                "WARRIOR",
                "MAGE",
                "ARCHER",
                "HEALER"
            )
        );

        filterCombo.getSelectionModel().selectFirst();

        nameField.setTextFormatter(
            new javafx.scene.control.TextFormatter<String>(
                change -> {
                    if (change.getControlNewText().length() > 20) {
                        return null;
                    }
                    return change;
                }
            )
        );

        nameCounter.setText("0/20");
        saveButton.setDisable(true);
        deleteButton.setDisable(true);

        // Listener penghitung nama
        nameField.textProperty().addListener(
            (observable, oldValue, newValue) -> {

                int length = newValue.length();
                nameCounter.setText(length + "/20");

                saveButton.setDisable(
                    newValue.trim().isEmpty()
                );

                if (statusLabel.getText().startsWith("Error:")) {
                    statusLabel.setText(
                        "Silakan lengkapi data karakter."
                    );
                }
            }
        );

        // Keyboard event
        nameField.setOnKeyPressed(this::handleNameKey);

        // Enter pada kolom level
        levelField.setOnAction(event -> handleSave());

        // Filter ditangani oleh onAction di FXML

        updateDisplay();

        statusLabel.setText("Aplikasi siap digunakan.");
    }

    // SIMPAN KARAKTER

    @FXML
    private void handleSave() {

        try {

            String name = nameField.getText().trim();
            String levelText = levelField.getText().trim();
            CharacterType type = typeComboBox.getValue();

            if (name.isEmpty()) {
                showError("Nama karakter wajib diisi.");
                nameField.requestFocus();
                return;
            }

            if (levelText.isEmpty()) {
                showError("Level karakter wajib diisi.");
                levelField.requestFocus();
                return;
            }

            if (type == null) {
                showError("Silakan pilih role karakter.");
                typeComboBox.requestFocus();
                return;
            }

            int level = Integer.parseInt(levelText);

            Character character =
                new Character(name, type, level);

            characterManager.addCharacter(character);

            selectedCharacter = null;
            deleteButton.setDisable(true);

            resetForm();
            updateDisplay();

            statusLabel.setText(
                "Karakter " + name + " berhasil ditambahkan."
            );

        } catch (NumberFormatException e) {

            showError("Level harus berupa angka.");

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());
        }
    }

    // RESET FORM

    @FXML
    private void handleReset() {

        resetForm();

        statusLabel.setText(
            "Form berhasil dibersihkan."
        );
    }

    private void resetForm() {

        nameField.clear();
        levelField.clear();

        typeComboBox.getSelectionModel().clearSelection();

        nameCounter.setText("0/20");
        saveButton.setDisable(true);

        nameField.requestFocus();
    }

    // KEY EVENT

    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {

            resetForm();

            statusLabel.setText(
                "Form dibersihkan menggunakan tombol Escape."
            );

            event.consume();
        }
    }

    // FILTER ROLE

@FXML
private void handleFilter() {
    selectedCharacter = null;
    deleteButton.setDisable(true);
    updateCharacterList();
}

    // UPDATE DISPLAY

    private void updateDisplay() {

        updateCharacterList();
        updateStatistics();
    }

    // UPDATE DAFTAR KARAKTER

    private void updateCharacterList() {

        characterList.getChildren().clear();

        String selectedFilter = filterCombo.getValue();

        List<Character> characters;

        if (selectedFilter == null
                || selectedFilter.equals("Semua Role")) {

            characters = characterManager.getAllCharacters();

        } else {

            CharacterType type =
                CharacterType.valueOf(selectedFilter);

            characters = characterManager.findByType(type);
        }

        int total = characterManager.getTotalCharacters();

        headerCountLabel.setText(
            characters.size() + " dari " + total + " karakter"
        );

        if (characters.isEmpty()) {

            Label emptyLabel = new Label(
                "Belum ada karakter yang sesuai."
            );

            emptyLabel.setStyle(
                "-fx-text-fill: #7F8C9A;"
                + "-fx-font-size: 14px;"
                + "-fx-padding: 20px;"
            );

            characterList.getChildren().add(emptyLabel);
            return;
        }

        for (Character character : characters) {

            HBox card = createCharacterCard(character);
            characterList.getChildren().add(card);
        }

        updateSelectionStyle();
    }

    // MEMBUAT CARD KARAKTER

    private HBox createCharacterCard(Character character) {

        Label nameLabel = new Label(character.getName());

        nameLabel.setFont(Font.font(15));

        nameLabel.setStyle(
            "-fx-font-weight: bold;"
            + "-fx-text-fill: #263449;"
        );

        Label detailLabel = new Label(
            character.getType()
            + " | Level "
            + character.getLevel()
        );

        detailLabel.setStyle(
            "-fx-text-fill: #64748B;"
            + "-fx-font-size: 12px;"
        );

        VBox information = new VBox(
            5,
            nameLabel,
            detailLabel
        );

        HBox.setHgrow(information, Priority.ALWAYS);

        Label roleLabel = new Label(
            character.getType().toString()
        );

        roleLabel.setStyle(
            "-fx-background-color: #E8EEF8;"
            + "-fx-text-fill: #334155;"
            + "-fx-padding: 6 10;"
            + "-fx-background-radius: 12;"
        );

        HBox card = new HBox(
            12,
            information,
            roleLabel
        );

        card.setAlignment(
            javafx.geometry.Pos.CENTER_LEFT
        );

        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(normalCardStyle());

        // Mouse hover
        card.setOnMouseEntered(event -> {

            if (selectedCharacter != character) {
                card.setStyle(hoverCardStyle());
            }
        });

        card.setOnMouseExited(event -> {

            if (selectedCharacter != character) {
                card.setStyle(normalCardStyle());
            }
        });

        // Mouse click dan double click
        card.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {

                selectedCharacter = character;

                nameField.setText(character.getName());

                deleteButton.setDisable(false);

                updateSelectionStyle();

                nameField.requestFocus();

            } else {

                if (selectedCharacter == character) {

                    selectedCharacter = null;
                    deleteButton.setDisable(true);

                } else {

                    selectedCharacter = character;
                    deleteButton.setDisable(false);
                }

                updateSelectionStyle();
            }
        });

        return card;
    }

    // STYLE CARD

    private String normalCardStyle() {

        return
            "-fx-background-color: white;"
            + "-fx-padding: 14;"
            + "-fx-background-radius: 10;"
            + "-fx-border-color: #E2E8F0;"
            + "-fx-border-radius: 10;"
            + "-fx-cursor: hand;";
    }

    private String hoverCardStyle() {

        return
            "-fx-background-color: #F1F5F9;"
            + "-fx-padding: 14;"
            + "-fx-background-radius: 10;"
            + "-fx-border-color: #94A3B8;"
            + "-fx-border-radius: 10;"
            + "-fx-cursor: hand;";
    }

    private String selectedCardStyle() {

        return
            "-fx-background-color: #DBEAFE;"
            + "-fx-padding: 14;"
            + "-fx-background-radius: 10;"
            + "-fx-border-color: #2563EB;"
            + "-fx-border-width: 2;"
            + "-fx-border-radius: 10;"
            + "-fx-cursor: hand;";
    }

    private void updateSelectionStyle() {

        String selectedFilter = filterCombo.getValue();

        List<Character> characters;

        if (selectedFilter == null
                || selectedFilter.equals("Semua Role")) {

            characters = characterManager.getAllCharacters();

        } else {

            characters = characterManager.findByType(
                CharacterType.valueOf(selectedFilter)
            );
        }

        for (int i = 0; i < characters.size(); i++) {

            if (i >= characterList.getChildren().size()) {
                break;
            }

            if (!(characterList.getChildren().get(i) instanceof HBox)) {
                continue;
            }

            HBox card = (HBox) characterList.getChildren().get(i);

            Character character = characters.get(i);

            if (selectedCharacter == character) {
                card.setStyle(selectedCardStyle());
            } else {
                card.setStyle(normalCardStyle());
            }
        }
    }

    // HAPUS KARAKTER

    @FXML
    private void handleDelete() {

        if (selectedCharacter == null) {
            return;
        }

        Alert confirmation = new Alert(
            Alert.AlertType.CONFIRMATION
        );

        confirmation.setTitle("Konfirmasi Hapus");
        confirmation.setHeaderText("Hapus Karakter");

        confirmation.setContentText(
            "Apakah Anda yakin ingin menghapus "
            + selectedCharacter.getName() + "?"
        );

        Optional<ButtonType> result =
            confirmation.showAndWait();

        if (result.isPresent()
                && result.get() == ButtonType.OK) {

            String deletedName =
                selectedCharacter.getName();

            boolean removed =
                characterManager.removeCharacter(deletedName);

            if (removed) {

                selectedCharacter = null;

                deleteButton.setDisable(true);

                updateDisplay();

                statusLabel.setText(
                    "Karakter " + deletedName
                    + " berhasil dihapus."
                );
            }
        }
    }

    // STATISTIK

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

        if (highest == null) {

            highestLevelLabel.setText("-");

        } else {

            highestLevelLabel.setText(
                highest.getName()
                + " (Level "
                + highest.getLevel()
                + ")"
            );
        }
    }

    // PESAN ERROR

    private void showError(String message) {

        statusLabel.setText("Error: " + message);

        Alert alert = new Alert(
            Alert.AlertType.WARNING
        );

        alert.setTitle("Input Tidak Valid");
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
