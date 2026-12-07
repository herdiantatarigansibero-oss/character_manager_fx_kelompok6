
package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    // 1. Menambahkan karakter
    public void addCharacter(Character character) {

        if (character == null) {
            throw new IllegalArgumentException(
                "Character tidak boleh kosong"
            );
        }

        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                "Nama karakter sudah digunakan"
            );
        }

        characters.add(character);
    }

    // 2. Memeriksa nama duplikat
    public boolean isNameTaken(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }

        return false;
    }

    // 3. Mencari karakter berdasarkan nama
    public Character findCharacter(String name) {

        if (name == null) {
            return null;
        }

        for (Character character : characters) {
            if (character.getName().equalsIgnoreCase(name.trim())) {
                return character;
            }
        }

        return null;
    }

    // 4. Menghapus karakter
    public boolean removeCharacter(String name) {

        Character character = findCharacter(name);

        if (character != null) {
            characters.remove(character);
            return true;
        }

        return false;
    }

    // 5. Menghitung jumlah karakter
    public int getTotalCharacters() {
        return characters.size();
    }

    // 6. Mengambil semua karakter
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    // 7. Menghitung rata-rata level
    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Character character : characters) {
            total += character.getLevel();
        }

        return (double) total / characters.size();
    }

    // ==========================================
    // FITUR TAMBAHAN 1
    // Menghitung jumlah karakter berdasarkan tipe
    // ==========================================
    public int getCharacterCountByType(CharacterType type) {

        if (type == null) {
            return 0;
        }

        int count = 0;

        for (Character character : characters) {
            if (character.getType() == type) {
                count++;
            }
        }

        return count;
    }

    // ==========================================
    // FITUR TAMBAHAN 2
    // Mendapatkan karakter dengan level tertinggi
    // ==========================================
    public Character getHighestLevelCharacter() {

        if (characters.isEmpty()) {
            return null;
        }

        Character highest = characters.get(0);

        for (Character character : characters) {
            if (character.getLevel() > highest.getLevel()) {
                highest = character;
            }
        }

        return highest;
    }
}
