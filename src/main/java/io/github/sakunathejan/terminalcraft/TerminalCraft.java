package io.github.sakunathejan.terminalcraft;

import io.github.sakunathejan.terminalcraft.text.Text;

public class TerminalCraft {

    private static final Text TEXT = new Text();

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
        return TEXT.reverseText(text);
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

        return TEXT.boldText(text,isBold);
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
        return TEXT.changeTextColor(text,colorCode);
    }

    /**
     * Applies a custom background color to the provided text using a hexadecimal color code.
     *
     * @param text      the text to be displayed with a background color
     * @param colorCode the hexadecimal color code used to determine the background color
     * @return the formatted text with the specified background color
     */
    public static String background(String text, String colorCode) {
        return TEXT.changeBackgroundColor(text,colorCode);
    }

    /**
     * Applies italic formatting to the provided text using ANSI escape sequences.
     *
     * @param text the text to be formatted
     * @return the formatted text with italic styling
     */
    public static String italic(String text) {
        return  text.isEmpty() ? "Text cannot be empty" : TEXT.italicText(text);
    }

    /**
     * Applies underline formatting to the provided text using ANSI escape sequences.
     *
     * @param text the text to be underlined
     * @return the formatted text with underline styling
     */
    public static String underline(String text) {
        return TEXT.underlineText(text);
    }

    /**
     * Applies strikethrough formatting to the provided text using ANSI escape sequences.
     *
     * @param text the text to be formatted
     * @return the formatted text with strikethrough styling
     */
    public static String strikethrough(String text) {
        return TEXT.strikethroughText(text);
    }



}
