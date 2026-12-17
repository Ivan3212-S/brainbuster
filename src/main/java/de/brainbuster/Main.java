package de.brainbuster;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Ui.banner();

        String name = "";
        while (name.isBlank()) {
            System.out.print(Ui.BOLD + "\nDein Name (h = Hilfe): " + Ui.RESET);
            name = scanner.nextLine().trim();
            if ("h".equalsIgnoreCase(name)) {
                Ui.help();
                name = "";
            }
        }

        System.out.println("\nViel Glück, " + Ui.YELLOW + name + Ui.RESET + "!");

        Player player = new Player(name);
        player.addPoints(new QuizGame().start(scanner));

        Leaderboard leaderboard = new Leaderboard();
        leaderboard.addPlayer(player);

        Ui.title("Rangliste");
        leaderboard.printLeaderboard();
        Ui.line();
    }
}
//test
