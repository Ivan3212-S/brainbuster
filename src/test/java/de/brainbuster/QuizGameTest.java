package de.brainbuster;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class QuizGameTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void redirectSystemOut() {
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreStreams() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    private int playWithInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
        return new QuizGame(QuizGame.defaultQuestions().subList(0, 2)).start();
    }

    private String printed() {
        return output.toString(StandardCharsets.UTF_8);
    }

    @Test
    void gameCanBeCreated() {
        assertNotNull(new QuizGame());
    }

    @Test
    void defaultGameAsksFiveDifferentQuestionsFromPool() {
        int count = QuizGame.QUESTIONS_PER_GAME;
        System.setIn(new ByteArrayInputStream("1\n".repeat(count).getBytes(StandardCharsets.UTF_8)));

        new QuizGame().start();

        String printed = printed();
        assertTrue(printed.contains("Frage " + count + " von " + count));
        long asked = QuizGame.defaultQuestions().stream()
                .filter(question -> printed.contains(question.getQuestion()))
                .count();
        assertEquals(count, asked);
    }

    @Test
    void poolHasMoreQuestionsThanOneGame() {
        assertTrue(QuizGame.defaultQuestions().size() > QuizGame.QUESTIONS_PER_GAME);
    }

    @Test
    void allCorrectAnswersGiveFullScore() {
        int score = playWithInput("1\n1\n");

        assertEquals(20, score);
        assertFalse(printed().contains("Falsch!"));
    }

    @Test
    void allWrongAnswersGiveZeroScore() {
        int score = playWithInput("2\n3\n");

        assertEquals(0, score);
        assertFalse(printed().contains("Richtig!"));
    }

    @Test
    void oneCorrectAnswerGivesTenPoints() {
        int score = playWithInput("1\n4\n");

        assertEquals(10, score);
        assertTrue(printed().contains("Richtig!"));
        assertTrue(printed().contains("Falsch!"));
    }

    @Test
    void answerOutsideRangeCountsAsWrong() {
        assertEquals(0, playWithInput("0\n99\n"));
    }

    @Test
    void questionsAndNumberedAnswersArePrinted() {
        playWithInput("1\n1\n");

        String printed = printed();
        assertTrue(printed.contains("Was ist die Hauptstadt von Deutschland?"));
        assertTrue(printed.contains("1. Berlin"));
        assertTrue(printed.contains("4. München"));
        assertTrue(printed.contains("Wofür steht CPU?"));
        assertTrue(printed.contains("1. Central Processing Unit"));
    }

    @Test
    void nonNumericInputThrowsException() {
        assertThrows(InputMismatchException.class, () -> playWithInput("abc\n"));
    }

    @Test
    void missingInputThrowsException() {
        assertThrows(NoSuchElementException.class, () -> playWithInput("1\n"));
    }
}
