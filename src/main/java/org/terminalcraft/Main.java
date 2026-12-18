package org.terminalcraft;


public class Main {

    public static void main(String[] args) {
        String a = TerminalCraft.foreground("Hello", "#8C0DCE");

        System.out.println(a);

        String b = TerminalCraft.background( a, "#FF8003");

        System.out.println(b);

        String c = TerminalCraft.italic(b);
        System.out.println(c);
    }
}