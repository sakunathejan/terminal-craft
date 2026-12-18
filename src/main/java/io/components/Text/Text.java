package io.components.Text;

public interface Text {
    String reverse(String text);
    String boldText(String text,boolean isBold);
    String changeTextColor(String text, String colorCode);
    String changeBackgroundColor(String text, String colorCode);
    String italicText(String text);
}
