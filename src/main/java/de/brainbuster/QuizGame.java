package de.brainbuster;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizGame {

    private final List<Question> questions = new ArrayList<>();

    public QuizGame() {

        questions.add(new Question(
                "Was ist die Hauptstadt von Deutschland?",
                new String[]{"Berlin", "Hamburg", "Köln", "München"},
                1));

        questions.add(new Question(
                "Wofür steht CPU?",
                new String[]{
                        "Central Processing Unit",
                        "Computer Program Unit",
                        "Control Processing Unit",
                        "Central Program Utility"},
                1));
    }

    public int start() {
        return start(new Scanner(System.in));
    }

    public int start(Scanner scanner) {
        int score = 0;

        for (int q = 0; q < questions.size(); q++) {
            Question question = questions.get(q);
            String[] answers = question.getAnswers();

            Ui.title("Frage " + (q + 1) + " von " + questions.size());
            System.out.println(Ui.BOLD + question.getQuestion() + Ui.RESET + "\n");

            for (int i = 0; i < answers.length; i++) {
                System.out.println("   " + Ui.CYAN + (i + 1) + ". " + answers[i] + Ui.RESET);
            }

            System.out.print("\nDeine Antwort (1-" + answers.length + "): ");
            int answer = scanner.nextInt();

            if (answer == question.getCorrectAnswer()) {
                score += 10;
                System.out.println(Ui.GREEN + "Richtig! +10 Punkte" + Ui.RESET);
            } else {
                String correct = answers[question.getCorrectAnswer() - 1];
                System.out.println(Ui.RED + "Falsch! Richtig wäre: " + correct + Ui.RESET);
            }

            System.out.println("Punktestand: " + score);
        }

        return score;
    }
}