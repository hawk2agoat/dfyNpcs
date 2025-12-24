package net.dungeonfy.dfyNpcs.npcs.utils;

public enum NpcType {
    QUEST,
    DIALOGUE,
    TRADE;

    public static NpcType fromString(String value) {
        return NpcType.valueOf(value.toUpperCase());
    }
}
