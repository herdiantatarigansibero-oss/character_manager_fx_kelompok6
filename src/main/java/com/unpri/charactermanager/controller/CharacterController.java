package com.unpri.charactermanager.controller;

import java.util.ArrayList;

import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private TextField levelField;

    @FXML private ComboBox<CharacterType> typeComboBox;
    @FXML private ComboBox<String> filterCombo;

    @FXML private Label nameCounter;
    @FXML private Button saveButton;
    @FXML private Button deleteButton;

    @FXML private VBox characterContainer;

    @FXML private Label totalLabel;
    @FXML private Label averageLabel;
    @FXML private Label filterCountLabel;
    @FXML private Label statusLabel;

    @FXML private Label warriorCountLabel;
    @FXML private Label mageCountLabel;
    @FXML private Label archerCountLabel;
    @FXML private Label healerCountLabel;
    @FXML private Label highestLevelLabel;

    private final CharacterManager manager = new CharacterManager();

    private VBox selectedCard;
    private Character selectedCharacter;

    private static final String NORMAL_STYLE =
            "-fx-background-color: white;" +
            "-fx-padding: 15;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #E2E8F0;" +
            "-fx-border-radius: 10;";

    private static final String HOVER_STYLE =
            "-fx-background-color: #EFF6FF;" +
            "-fx-padding: 15;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #60A5FA;" +
            "-fx-border-radius: 10;";

    private static final String SELECTED_STYLE =
            "-fx-background-color: #DBEAFE;" +
            "-fx-padding: 15;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #2563EB;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 10;";

    // INITIALIZE
    @FXML
    public void initialize() {

        typeComboBox.getItems().setAll(CharacterType.values());

        filterCombo.getItems().setAll(
                "Semua",
                "WARRIOR",
                "MAGE",
                "ARCHER",
                "HEALER"
        );

        filterCombo.getSelectionModel().selectFirst();

        // ChangeListener untuk penghitung nama dan tombol Simpan.
        nameField.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    String name = newValue == null ? "" : newValue;

                    nameCounter.setText(name.length() + "/20");

                    saveButton.setDisable(
                            name.trim().isEmpty() || name.length() > 20
                    );

                    statusLabel.setText("");
                }
        );

        deleteButton.setDisable(true);
        saveButton.setDisable(true);

        refreshList();
    }

    // SIMPAN KARAKTER
    @FXML
    private void handleSave() {

        String name = nameField.getText() == null
                ? ""
                : nameField.getText().trim();

        if (name.isEmpty()) {
            statusLabel.setText("Nama tidak boleh kosong.");
            return;
        }

        if (name.length() > 20) {
            statusLabel.setText("Nama maksimal 20 karakter.");
            return;
        }

        if (typeComboBox.getValue() == null) {
            statusLabel.setText("Pilih tipe karakter terlebih dahulu.");
            return;
        }

        int level;

        try {
            level = Integer.parseInt(levelField.getText().trim());

        } catch (NumberFormatException exception) {
            statusLabel.setText("Level harus diisi dengan angka.");
            return;
        }

        if (level < 1 || level > 99) {
            statusLabel.setText(
                    "Level harus berada di antara 1 sampai 99."
            );
            return;
        }

        Character newCharacter = new Character(
                name,
                level,
                typeComboBox.getValue()
        );

        if (!manager.addCharacter(newCharacter)) {
            statusLabel.setText("Nama karakter sudah digunakan.");
            return;
        }

        refreshList();
        resetForm();

        statusLabel.setText("Karakter berhasil disimpan.");
    }

    // RESET FORM
    @FXML
    private void handleReset() {

        resetForm();

        statusLabel.setText("Form berhasil dibersihkan.");
    }

    private void resetForm() {

        nameField.clear();
        levelField.clear();

        typeComboBox.getSelectionModel().clearSelection();

        nameField.requestFocus();
    }

    // KEYBOARD EVENT: ESCAPE
    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {

            resetForm();

            statusLabel.setText("Form berhasil dibersihkan.");

            event.consume();
        }
    }

    // FILTER KARAKTER
    @FXML
    private void handleFilter() {
        refreshList();
    }

    // REFRESH DATA
    private void refreshList() {

        characterContainer.getChildren().clear();

        String selectedFilter = filterCombo.getValue();

        ArrayList<Character> characters;

        if (selectedFilter == null || selectedFilter.equals("Semua")) {

            characters = manager.getAllCharacters();

        } else {

            CharacterType selectedType =
                    CharacterType.valueOf(selectedFilter);

            characters = manager.findByType(selectedType);
        }

        for (Character character : characters) {

            characterContainer.getChildren().add(
                    createCharacterCard(character)
            );
        }

        totalLabel.setText(
                String.valueOf(manager.getTotalCharacters())
        );

        averageLabel.setText(
                String.format("%.2f", manager.getAverageLevel())
        );

        filterCountLabel.setText(
                characters.size() + " dari "
                + manager.getTotalCharacters()
        );

        updateRoleStatistics();
        updateHighestLevelLabel();

        selectedCard = null;
        selectedCharacter = null;

        deleteButton.setDisable(true);
    }

    // STATISTIK ROLE
    private void updateRoleStatistics() {

        warriorCountLabel.setText(
                String.valueOf(manager.countByType(CharacterType.WARRIOR))
        );

        mageCountLabel.setText(
                String.valueOf(manager.countByType(CharacterType.MAGE))
        );

        archerCountLabel.setText(
                String.valueOf(manager.countByType(CharacterType.ARCHER))
        );

        healerCountLabel.setText(
                String.valueOf(manager.countByType(CharacterType.HEALER))
        );
    }

    // LEVEL TERTINGGI
    private void updateHighestLevelLabel() {

        ArrayList<Character> characters =
                manager.getAllCharacters();

        if (characters.isEmpty()) {
            highestLevelLabel.setText("Belum ada karakter");
            return;
        }

        Character highest = characters.get(0);

        for (Character character : characters) {

            if (character.getLevel() > highest.getLevel()) {
                highest = character;
            }
        }

        highestLevelLabel.setText(
                highest.getName() + " - Level "
                + highest.getLevel()
        );
    }

    // MEMBUAT CARD KARAKTER
    private VBox createCharacterCard(Character character) {

        VBox card = new VBox(7);

        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(NORMAL_STYLE);

        Label nameLabel = new Label(character.getName());

        nameLabel.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #172554;"
        );

        Label typeLabel = new Label(
                "Role: " + character.getType()
        );

        Label levelLabel = new Label(
                "Level: " + character.getLevel()
        );

        typeLabel.setStyle("-fx-text-fill: #64748B;");
        levelLabel.setStyle("-fx-text-fill: #64748B;");

        card.getChildren().addAll(
                nameLabel,
                typeLabel,
                levelLabel
        );

        // Mouse entered
        card.setOnMouseEntered(event -> {

            if (card != selectedCard) {
                card.setStyle(HOVER_STYLE);
            }
        });

        // Mouse exited
        card.setOnMouseExited(event -> {

            if (card != selectedCard) {
                card.setStyle(NORMAL_STYLE);
            }
        });

        // Mouse clicked dan double clicked
        card.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {

                selectCard(card, character);

                nameField.setText(character.getName());

                nameField.requestFocus();

                nameField.positionCaret(
                        nameField.getText().length()
                );

                statusLabel.setText(
                        "Nama karakter disalin ke form."
                );

            } else if (event.getClickCount() == 1) {

                selectCard(card, character);
            }
        });

        return card;
    }

    // MEMILIH CARD
    private void selectCard(
            VBox card,
            Character character
    ) {

        if (selectedCard != null && selectedCard != card) {
            selectedCard.setStyle(NORMAL_STYLE);
        }

        selectedCard = card;
        selectedCharacter = character;

        selectedCard.setStyle(SELECTED_STYLE);

        deleteButton.setDisable(false);

        statusLabel.setText(
                "Dipilih: " + character.getName()
                + " | Level: " + character.getLevel()
                + " | Role: " + character.getType()
        );
    }

    // HAPUS KARAKTER
    @FXML
    private void handleDelete() {

        if (selectedCharacter == null) {

            statusLabel.setText(
                    "Pilih karakter yang ingin dihapus."
            );

            return;
        }

        String characterName = selectedCharacter.getName();

        boolean deleted = manager.removeCharacter(characterName);

        if (deleted) {

            refreshList();

            statusLabel.setText(
                    "Karakter " + characterName
                    + " berhasil dihapus."
            );

        } else {

            statusLabel.setText("Karakter gagal dihapus.");
        }
    }
}
