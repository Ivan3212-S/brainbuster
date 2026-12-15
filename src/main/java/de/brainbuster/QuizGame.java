package de.brainbuster;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class QuizGame {

    static final int QUESTIONS_PER_GAME = 5;

    private final List<Question> questions;

    public QuizGame() {
        List<Question> pool = new ArrayList<>(defaultQuestions());
        Collections.shuffle(pool);
        this.questions = new ArrayList<>(pool.subList(0, QUESTIONS_PER_GAME));
    }

    public QuizGame(List<Question> questions) {
        this.questions = new ArrayList<>(questions);
    }

    static List<Question> defaultQuestions() {
        return List.of(
                new Question("Was ist die Hauptstadt von Deutschland?",
                        new String[]{"Berlin", "Hamburg", "Köln", "München"}, 1),
                new Question("Wofür steht CPU?",
                        new String[]{"Central Processing Unit", "Computer Program Unit",
                                "Control Processing Unit", "Central Program Utility"}, 1),
                new Question("Wie viele Bits hat ein Byte?",
                        new String[]{"4", "16", "8", "32"}, 3),
                new Question("Welcher Planet ist der Sonne am nächsten?",
                        new String[]{"Venus", "Merkur", "Mars", "Erde"}, 2),
                new Question("Was ist 7 * 8?",
                        new String[]{"54", "64", "48", "56"}, 4),
                new Question("Welche Sprache läuft in der JVM?",
                        new String[]{"Java", "C", "Assembler", "HTML"}, 1),
                new Question("Wofür steht RAM?",
                        new String[]{"Read Access Memory", "Random Access Memory",
                                "Rapid Action Memory", "Run All Memory"}, 2),
                new Question("Wie viele Bundesländer hat Deutschland?",
                        new String[]{"12", "14", "16", "18"}, 3),
                new Question("Welches Tool wird hier zum Bauen genutzt?",
                        new String[]{"Gradle", "npm", "Make", "Maven"}, 4),
                new Question("Was ist die Binärzahl 1010 im Dezimalsystem?",
                        new String[]{"10", "8", "12", "5"}, 1),
                new Question("Welches Protokoll nutzt Port 443?",
                        new String[]{"FTP", "HTTP", "HTTPS", "SSH"}, 3),
                new Question("Wer hat die Relativitätstheorie entwickelt?",
                        new String[]{"Newton", "Einstein", "Tesla", "Curie"}, 2),
                new Question("Welcher Fluss fließt durch Köln?",
                        new String[]{"Elbe", "Donau", "Main", "Rhein"}, 4),
                new Question("Was bedeutet \"CI\" bei einer Pipeline?",
                        new String[]{"Continuous Integration", "Code Inspection",
                                "Central Interface", "Commit Index"}, 1),
                new Question("Wie viele Kontinente gibt es?",
                        new String[]{"5", "6", "7", "8"}, 3),
                new Question("Was ist der höchste Berg der Welt?",
                        new String[]{"K2", "Mount Everest", "Zugspitze", "Mont Blanc"}, 2),
                new Question("Welches Zeichen beendet in Java eine Anweisung?",
                        new String[]{":", ".", ";", ","}, 3),
                new Question("Was ist H2O?",
                        new String[]{"Salz", "Sauerstoff", "Wasserstoff", "Wasser"}, 4),
                new Question("Wie viele Minuten hat eine Stunde?",
                        new String[]{"60", "100", "30", "90"}, 1),
                new Question("Welcher Befehl lädt Änderungen zu GitHub hoch?",
                        new String[]{"git pull", "git push", "git init", "git clone"}, 2)
        );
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