package de.brainbuster;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Question {

    private final String question;
    private final String[] answers;
    private final int correctAnswer;

    public Question(String question, String[] answers, int correctAnswer) {
        this.question = question;
        this.answers = answers;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestion() {
        return question;
    }

    public String[] getAnswers() {
        return answers;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }

    public Question withShuffledAnswers() {
        List<String> shuffled = new ArrayList<>(Arrays.asList(answers));
        Collections.shuffle(shuffled);
        String correct = answers[correctAnswer - 1];
        return new Question(question, shuffled.toArray(new String[0]), shuffled.indexOf(correct) + 1);
    }
}