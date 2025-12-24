package net.dungeonfy.dfyNpcs.npcs.utils;

public enum DialogueType {
    RANDOM,
    ORDERED;

    public static DialogueType fromString(String val) {
        return DialogueType.valueOf(val.toUpperCase());
    }
}
