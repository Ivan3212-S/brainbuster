package de.brainbuster;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuestionTest {

    @Test
    void questionContainsText() {
        Question question = new Question("Test", new String[]{"A"}, 1);

        assertEquals("Test", question.getQuestion());
    }

    @Test
    void questionReturnsAnswersInGivenOrder() {
        String[] answers = {"Berlin", "Hamburg", "Köln", "München"};
        Question question = new Question("Hauptstadt?", answers, 1);

        assertArrayEquals(
                new String[]{"Berlin", "Hamburg", "Köln", "München"},
                question.getAnswers());
    }

    @Test
    void questionReturnsCorrectAnswer() {
        Question question = new Question("Test", new String[]{"A", "B", "C"}, 3);

        assertEquals(3, question.getCorrectAnswer());
    }

    @Test
    void questionAcceptsEmptyAnswers() {
        Question question = new Question("Test", new String[0], 0);

        assertEquals(0, question.getAnswers().length);
    }

    @Test
    void shuffledAnswersKeepCorrectAnswerText() {
        Question original = new Question("Hauptstadt?", new String[]{"Berlin", "Hamburg", "Köln", "München"}, 1);

        for (int i = 0; i < 20; i++) {
            Question shuffled = original.withShuffledAnswers();

            assertEquals("Hauptstadt?", shuffled.getQuestion());
            assertEquals(4, shuffled.getAnswers().length);
            assertEquals("Berlin", shuffled.getAnswers()[shuffled.getCorrectAnswer() - 1]);
        }
    }

    @Test
    void shuffledAnswersChangePositionOverTime() {
        Question original = new Question("Hauptstadt?", new String[]{"Berlin", "Hamburg", "Köln", "München"}, 1);

        boolean moved = false;
        for (int i = 0; i < 100 && !moved; i++) {
            moved = original.withShuffledAnswers().getCorrectAnswer() != 1;
        }

        assertTrue(moved);
    }
}
