
package com.unpri.charactermanager.model;

public enum CharacterType {

    WARRIOR("Warrior", "Karakter petarung"),
    MAGE("Mage", "Karakter pengguna sihir"),
    ARCHER("Archer", "Karakter pemanah"),
    HEALER("Healer", "Karakter penyembuh");

    private final String displayName;
    private final String description;

    // Constructor
    CharacterType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    // Mengambil nama tampilan
    public String getDisplayName() {
        return displayName;
    }

    // Mengambil deskripsi tipe
    public String getDescription() {
        return description;
    }

    // Mengambil tipe berdasarkan nama
    public static CharacterType fromString(String value) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Tipe karakter tidak boleh kosong"
            );
        }

        for (CharacterType type : values()) {
            if (type.name().equalsIgnoreCase(value.trim())
                    || type.displayName.equalsIgnoreCase(value.trim())) {
                return type;
            }
        }

        throw new IllegalArgumentException(
            "Tipe karakter tidak ditemukan: " + value
        );
    }

    // Menampilkan informasi tipe
    @Override
    public String toString() {
        return displayName;
    }
}
