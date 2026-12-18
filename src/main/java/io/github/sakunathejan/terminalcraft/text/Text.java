package io.github.sakunathejan.terminalcraft.text;

public class Text {

    private final TextFormatter formatter = new TextFormatter();

    public String reverseText(String text) {
        return formatter.reverse(text);
    }

    public String boldText(String text, boolean isBold){
        return formatter.boldText(text,isBold);
    }

    public String changeTextColor(String text, String colorCode) {
        return formatter.changeTextColor(text, colorCode);
    }

    public String changeBackgroundColor(String text, String colorCode) {
        return formatter.changeBackgroundColor(text, colorCode);
    }

    public String italicText(String text) {
        return formatter.italicText(text);
    }

    public String underlineText(String text) {
        return formatter.underlineText(text);
    }

    public String strikethroughText(String text) {
        return formatter.strikethroughText(text);
    }
}
