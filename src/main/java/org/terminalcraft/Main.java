package org.terminalcraft;


public class Main {

    public static void main(String[] args) {
        String a = TerminalCraft.background("Hello", "#FF2903");

        System.out.println(a);

        String b = TerminalCraft.background("Hello", "#FF8003");

        System.out.println(b);
    }
}