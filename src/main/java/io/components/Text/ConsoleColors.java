package io.components.Text;

public enum ConsoleColors {
    ANSI_RED_BACKGROUND("\u001B[41m"),
    ANSI_FOREGROUND_GREEN("\u001B[32m");

    private final String colorCode;

    ConsoleColors(String colorCode) {
        this.colorCode = colorCode;
    }

    public String getColorCode() {
        return this.colorCode;
    }
}
