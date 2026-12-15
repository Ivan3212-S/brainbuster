package de.brainbuster;

final class Ui {

    static final String RESET = "\u001B[0m";
    static final String BOLD = "\u001B[1m";
    static final String RED = "\u001B[31m";
    static final String GREEN = "\u001B[32m";
    static final String YELLOW = "\u001B[33m";
    static final String CYAN = "\u001B[36m";

    private static final String LINE = "==================================";

    private Ui() {
    }

    static void banner() {
        System.out.println(CYAN + BOLD + LINE);
        System.out.println("        B R A I N B U S T E R");
        System.out.println(LINE + RESET);
    }

    static void title(String text) {
        System.out.println("\n" + YELLOW + BOLD + "--- " + text + " ---" + RESET);
    }

    static void line() {
        System.out.println(CYAN + LINE + RESET);
    }

    static void help() {
        title("Hilfe");
        System.out.println("""
                1. Namen eingeben
                2. Fragen mit 1-4 beantworten
                3. Jede richtige Antwort = 10 Punkte
                4. Am Ende erscheint die Rangliste
                """);
    }
}
