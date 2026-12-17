package org.terminalcraft;

import io.components.Text.ConsoleColors;
import io.components.Text.TextFormatter;

public class Main {

    static ConsoleColors colors = ConsoleColors.ANSI_RED_BACKGROUND;
    static ConsoleColors backgroundColor = ConsoleColors.ANSI_FOREGROUND_GREEN;

    public static void main(String[] args) {
//        String formattedText = TerminalCraft.format("Hello world", true);
//
//        System.out.println(colors.getColorCode() + backgroundColor.getColorCode() + formattedText);

        String color = TerminalCraft.foreground("Hello", "#FF5733");
        System.out.println(color);

        String colors = TerminalCraft.foreground("Hello", "#39AC00");
        System.out.println(colors);
    }
}