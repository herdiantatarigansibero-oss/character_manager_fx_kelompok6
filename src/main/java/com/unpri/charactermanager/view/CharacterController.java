
package com.unpri.charactermanager.view;

// IMPORT MODEL
import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class CharacterController {

    // ==========================================
    // 1. MODEL
    // ==========================================

    private final CharacterManager characterManager =
            new CharacterManager();

    // ==========================================
    // 2. KOMPONEN VIEW
    // ==========================================

    @FXML private TextField nameField;
    @FXML private TextField levelField;

    @FXML private ComboBox<CharacterType> typeComboBox;

    @FXML private Label totalLabel;
    @FXML private Label averageLabel;

    @FXML private Label warriorCountLabel;
    @FXML private Label mageCountLabel;
    @FXML private Label archerCountLabel;
    @FXML private Label healerCountLabel;

    @FXML private Label highestLevelLabel;
    @FXML private Label statusLabel;

    @FXML private VBox characterList;

    // ==========================================
    // 3. INITIALIZE
    // ==========================================

    @FXML
    public void initialize() {

        if (nameField == null ||
                levelField == null ||
                typeComboBox == null ||
                totalLabel == null ||
                averageLabel == null ||
                warriorCountLabel == null ||
                mageCountLabel == null ||
                archerCountLabel == null ||
                healerCountLabel == null ||
                highestLevelLabel == null ||
                statusLabel == null ||
                characterList == null) {

            throw new IllegalStateException(
                    "Komponen FXML belum terhubung dengan Controller."
            );
        }

        typeComboBox.getItems().setAll(CharacterType.values());

        updateDisplay();

        statusLabel.setText("Aplikasi siap digunakan.");
    }

    // ==========================================
    // 4. MENAMBAHKAN KARAKTER
    // ==========================================

    @FXML
    private void handleSave() {

        try {

            String name = nameField.getText().trim();
            String levelText = levelField.getText().trim();

            CharacterType type = typeComboBox.getValue();

            if (name.isEmpty()) {
                showAlert(
                        "Input Tidak Valid",
                        "Nama karakter wajib diisi."
                );
                return;
            }

            if (levelText.isEmpty()) {
                showAlert(
                        "Input Tidak Valid",
                        "Level karakter wajib diisi."
                );
                return;
            }

            if (type == null) {
                showAlert(
                        "Input Tidak Valid",
                        "Silakan pilih tipe karakter."
                );
                return;
            }

            int level = Integer.parseInt(levelText);

            if (level < 1 || level > 99) {
                showAlert(
                        "Input Tidak Valid",
                        "Level harus berada antara 1 sampai 99."
                );
                return;
            }

            Character character =
                    new Character(name, type, level);

            characterManager.addCharacter(character);

            updateDisplay();

            clearForm();

            statusLabel.setText(
                    "Karakter berhasil ditambahkan."
            );

        } catch (NumberFormatException e) {

            showAlert(
                    "Input Tidak Valid",
                    "Level harus berupa angka."
            );

        } catch (IllegalArgumentException e) {

            showAlert(
                    "Gagal Menambahkan Karakter",
                    e.getMessage()
            );
        }
    }

    // ==========================================
    // 5. RESET FORM
    // ==========================================

    @FXML
    private void handleReset() {

        clearForm();

        statusLabel.setText(
                "Form berhasil dibersihkan."
        );
    }

    private void clearForm() {

        nameField.clear();
        levelField.clear();
        typeComboBox.setValue(null);
    }

    // ==========================================
    // 6. UPDATE DISPLAY
    // ==========================================

    private void updateDisplay() {

        updateCharacterList();
        updateStatistics();
    }

    // ==========================================
    // 7. MENAMPILKAN DAFTAR KARAKTER
    // ==========================================

    private void updateCharacterList() {

        characterList.getChildren().clear();

        for (Character character :
                characterManager.getAllCharacters()) {

            HBox card = new HBox(15);

            card.setPadding(new Insets(12));

            card.setStyle(
                    "-fx-background-color: white;" +
                    "-fx-background-radius: 8;" +
                    "-fx-border-color: #E2E8F0;" +
                    "-fx-border-radius: 8;"
            );

            VBox information = new VBox(5);

            Label nameLabel = new Label(
                    character.getName()
            );

            nameLabel.setStyle(
                    "-fx-font-size: 15px;" +
                    "-fx-font-weight: bold;"
            );

            Label detailLabel = new Label(
                    character.getType().name()
                    + " | Level "
                    + character.getLevel()
            );

            information.getChildren().addAll(
                    nameLabel,
                    detailLabel
            );

            // TOMBOL HAPUS

            Button deleteButton = new Button("Hapus");

            deleteButton.setStyle(
                    "-fx-background-color: #DC3545;" +
                    "-fx-text-fill: white;"
            );

            deleteButton.setOnAction(event -> {

                Alert confirmation = new Alert(
                        Alert.AlertType.CONFIRMATION
                );

                confirmation.setTitle("Konfirmasi Hapus");
                confirmation.setHeaderText(
                        "Hapus karakter?"
                );

                confirmation.setContentText(
                        "Apakah kamu yakin ingin menghapus "
                        + character.getName() + "?"
                );

                confirmation.showAndWait().ifPresent(response -> {

                    if (response == ButtonType.OK) {

                        boolean removed =
                                characterManager.removeCharacter(
                                        character.getName()
                                );

                        if (removed) {

                            updateDisplay();

                            statusLabel.setText(
                                    "Karakter berhasil dihapus."
                            );

                        } else {

                            statusLabel.setText(
                                    "Karakter tidak ditemukan."
                            );
                        }
                    }
                });
            });

            card.getChildren().addAll(
                    information,
                    deleteButton
            );

            characterList.getChildren().add(card);
        }
    }

    // ==========================================
    // 8. MEMPERBARUI STATISTIK
    // ==========================================

    private void updateStatistics() {

        // TOTAL KARAKTER

        totalLabel.setText(
                String.valueOf(
                        characterManager.getTotalCharacters()
                )
        );

        // RATA-RATA LEVEL

        averageLabel.setText(
                String.format(
                        "%.1f",
                        characterManager.getAverageLevel()
                )
        );

        // WARRIOR

        warriorCountLabel.setText(
                String.valueOf(
                        characterManager.getCharacterCountByType(
                                CharacterType.WARRIOR
                        )
                )
        );

        // MAGE

        mageCountLabel.setText(
                String.valueOf(
                        characterManager.getCharacterCountByType(
                                CharacterType.MAGE
                        )
                )
        );

        // ARCHER

        archerCountLabel.setText(
                String.valueOf(
                        characterManager.getCharacterCountByType(
                                CharacterType.ARCHER
                        )
                )
        );

        // HEALER

        healerCountLabel.setText(
                String.valueOf(
                        characterManager.getCharacterCountByType(
                                CharacterType.HEALER
                        )
                )
        );

        // LEVEL TERTINGGI

        Character highest =
                characterManager.getHighestLevelCharacter();

        if (highest != null) {

            highestLevelLabel.setText(
                    highest.getName()
                    + " - Level "
                    + highest.getLevel()
            );

        } else {

            highestLevelLabel.setText(
                    "Belum ada karakter"
            );
        }
    }

    // ==========================================
    // 9. ALERT
    // ==========================================

    private void showAlert(
            String title,
            String message) {

        Alert alert = new Alert(
                Alert.AlertType.ERROR
        );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
