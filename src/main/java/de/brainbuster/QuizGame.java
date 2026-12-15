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
        this.questions = new ArrayList<>();
        for (Question question : pool.subList(0, QUESTIONS_PER_GAME)) {
            questions.add(question.withShuffledAnswers());
        }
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
                        new String[]{"git pull", "git push", "git init", "git clone"}, 2),
                new Question("Was ist die Hauptstadt von Frankreich?",
                        new String[]{"Paris", "Lyon", "Marseille", "Nizza"}, 1),
                new Question("Was ist die Hauptstadt von Italien?",
                        new String[]{"Rom", "Mailand", "Venedig", "Neapel"}, 1),
                new Question("Was ist die Hauptstadt von Spanien?",
                        new String[]{"Madrid", "Barcelona", "Sevilla", "Valencia"}, 1),
                new Question("Was ist der größte Ozean?",
                        new String[]{"Pazifik", "Atlantik", "Indischer Ozean", "Arktischer Ozean"}, 1),
                new Question("Wie viele Tage hat ein Schaltjahr?",
                        new String[]{"366", "365", "364", "360"}, 1),
                new Question("Was ist 12 * 12?",
                        new String[]{"144", "124", "132", "156"}, 1),
                new Question("Was ist die Wurzel aus 81?",
                        new String[]{"9", "8", "7", "18"}, 1),
                new Question("Wie viele Seiten hat ein Sechseck?",
                        new String[]{"6", "5", "8", "7"}, 1),
                new Question("Welcher Datentyp speichert in Java Ganzzahlen?",
                        new String[]{"int", "String", "boolean", "char"}, 1),
                new Question("Wofür steht HTML?",
                        new String[]{"HyperText Markup Language", "High Tech Modern Language",
                                "Home Tool Markup Language", "Hyper Transfer Main Link"}, 1),
                new Question("Wofür steht SQL?",
                        new String[]{"Structured Query Language", "Simple Question Language",
                                "System Quality Level", "Sequential Query Logic"}, 1),
                new Question("Welche Zahl ist eine Primzahl?",
                        new String[]{"13", "15", "21", "27"}, 1),
                new Question("Welches Gas atmen Menschen zum Leben ein?",
                        new String[]{"Sauerstoff", "Stickstoff", "Kohlendioxid", "Helium"}, 1),
                new Question("Welches Tier ist das größte Säugetier?",
                        new String[]{"Blauwal", "Elefant", "Giraffe", "Nilpferd"}, 1),
                new Question("In welchem Jahr fiel die Berliner Mauer?",
                        new String[]{"1989", "1990", "1985", "1961"}, 1),
                new Question("Wie viele Spieler hat eine Fußballmannschaft auf dem Feld?",
                        new String[]{"11", "10", "12", "9"}, 1),
                new Question("Welche Farbe entsteht aus Blau und Gelb?",
                        new String[]{"Grün", "Lila", "Orange", "Braun"}, 1),
                new Question("Welches Betriebssystem stammt von Microsoft?",
                        new String[]{"Windows", "macOS", "Linux", "Android"}, 1),
                new Question("Wie heißt die Versionsverwaltung, die GitHub nutzt?",
                        new String[]{"Git", "SVN", "Mercurial", "CVS"}, 1),
                new Question("Was ist 2 hoch 10?",
                        new String[]{"1024", "1000", "512", "2048"}, 1)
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