package com.unpri.charactermanager.model;

public final class Character {
    private final String name;
    private final CharacterType type;
    private final int level;

    public Character(String name, CharacterType type, int level) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama karakter tidak boleh kosong.");
        }
        if (type == null) {
            throw new IllegalArgumentException("Tipe karakter wajib diisi.");
        }
        if (level < 1) {
            throw new IllegalArgumentException("Level karakter minimal 1.");
        }
        this.name = name;
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }
}
