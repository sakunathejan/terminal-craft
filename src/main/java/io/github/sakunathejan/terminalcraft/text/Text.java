package io.github.sakunathejan.terminalcraft.text;

public class Text {

    private final TextFormatter formatter = new TextFormatter();

    public String reverseText(String text) {
        return text.isEmpty() ? "Parameters cannot be empty" : formatter.reverse(text);
    }

    public String boldText(String text, boolean isBold){
        return text.isEmpty() ? "Parameters cannot be empty" : formatter.boldText(text,isBold);
    }

    public String changeTextColor(String text, String colorCode) {
        return formatter.changeTextColor(text, colorCode);
    }

    public String changeBackgroundColor(String text, String colorCode) {
        return formatter.changeBackgroundColor(text, colorCode);
    }

    public String italicText(String text) {
        return text.isEmpty() ? "Parameters cannot be empty" : formatter.italicText(text);
    }

    public String underlineText(String text) {
        return text.isEmpty() ? "Parameters cannot be empty" : formatter.underlineText(text);
    }

    public String strikethroughText(String text) {
        return text.isEmpty() ? "Parameters cannot be empty" : formatter.strikethroughText(text);
    }
}
