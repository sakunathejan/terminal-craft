package io.github.sakunathejan.terminalcraft.text;

class TextFormatter{

    private int red;
    private int green;
    private int blue;

    /**
     * Reverses the provided text by iterating through its characters
     * from the last index to the first and appending each character
     * to a new String.
     *
     * @param text the text to be reversed
     * @return the reversed text
     */
    public String reverse(String text) {
       StringBuilder reversedText = new StringBuilder();

        for (int i = text.length() - 1; i >= 0; i--) {
            reversedText.append(text.charAt(i));
        }

        return reversedText.toString();
    }

    /**
     * Applies bold formatting to the provided text using ANSI escape codes
     * when the isBold flag is true. Otherwise, returns the original text
     * without any formatting.
     *
     * @param text   the text to be formatted
     * @param isBold determines whether bold formatting should be applied
     * @return the formatted text if bold is enabled, otherwise the original text
     */
    public String boldText(String text, boolean isBold) {
        if (isBold) {
            return "\u001B[1m" + text + "\u001B[0m";
        }
        return text.replaceAll("\\u001B\\[[0-9;]*m", "");
    }

    /**
     * Applies a custom text color using ANSI escape sequences.
     *
     * @param text      the text to be formatted
     * @param colorCode the hexadecimal color code used to determine the text color
     * @return the formatted text with the specified color
     */
    public String changeTextColor(String text, String colorCode) {

        colorCode = colorCode.replace("#", "");

        if (colorCode.length() == 6 && !text.isEmpty()) {
            red = Integer.parseInt(colorCode.substring(0, 2),16);
            green = Integer.parseInt((colorCode.substring(2, 4)),16);
            blue = Integer.parseInt((colorCode.substring(4, 6)),16);

        }else if(text.isEmpty()){
            return "Empty text";
        }else if(colorCode.length() < 6){
            return "Color code length is invalid";
        }

        return String.format("\u001B[38;2;%d;%d;%dm%s\u001B[0m",red,green,blue,text);
    }

    /**
     * Applies a custom background color using ANSI escape sequences.
     *
     * @param text      the text to be formatted
     * @param colorCode the hexadecimal color code used to determine the background color
     * @return the formatted text with the specified background color
     */
    public String changeBackgroundColor(String text, String colorCode) {

        if(text.isEmpty()||colorCode.isEmpty()){
            return "Parameters cannot be empty";
        }
        colorCode = colorCode.replace("#", "");

        if (colorCode.length() == 6) {
            red = Integer.parseInt(colorCode.substring(0, 2),16);
            green = Integer.parseInt((colorCode.substring(2, 4)),16);
            blue = Integer.parseInt((colorCode.substring(4, 6)),16);

        }else if(text.isEmpty()){
            return "Empty text";
        }else if(colorCode.length() < 6){
            return "Color code length is invalid";
        }
        return String.format("\u001B[48;2;%d;%d;%dm%s\u001B[0m",red,green,blue,text);
    }

    /**
     * Applies italic formatting to the provided text using ANSI escape sequences.
     *
     * @param text the text to be formatted
     * @return the formatted text with italic styling
     */
    public String italicText(String text) {

        return "\u001B[3m" + text + "\u001B[0m";
    }

    public String underlineText(String text) {
        return "\u001B[4m" + text + "\u001B[0m";
    }

    public String strikethroughText(String text) {
        return "\u001B[9m" + text + "\u001B[0m";
    }

    public String dimText(String text) {
        return "\u001B[2m" + text + "\u001B[22m";
    }
}
