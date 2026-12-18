package org.terminalcraft;

import io.components.Text.TextFormatter;

public class TerminalCraft {

    /**
     * Reverses the text provided by the user.
     *
     * Delegates the text reversal operation to the TextFormatter class
     * and returns the reversed text as a String.
     *
     * @param text the text to be reversed
     * @return the reversed text
     */
    public static String format(String text) {
        return new TextFormatter().reverse(text);
    }

    /**
     * Make the text provided by the user
     *
     * Delegate the text bold operation to the TextFormatter class
     * and returns the bold text as a String
     *
     * @param text
     * @param isBold
     * @return
     */
    public static String format(String text, boolean isBold) {
        return new TextFormatter().boldText(text,isBold);
    }

    /**
     * Reverses the text provided by the user.
     *
     * Delegates the text reversal operation to the TextFormatter class
     * and returns the reversed text as a String.
     *
     * @param text the text to be reversed
     * @return the reversed text
     */
    public static String foreground(String text, String colorCode) {
        return new TextFormatter().changeTextColor(text,colorCode);
    }

    public static String background(String text, String colorCode) {
        return new TextFormatter().changeBackgroundColor(text,colorCode);
    }



}
