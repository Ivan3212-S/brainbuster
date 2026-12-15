package de.brainbuster;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class LeaderboardTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream output;

    @BeforeEach
    void redirectSystemOut() {
        output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
    }

    @AfterEach
    void restoreSystemOut() {
        System.setOut(originalOut);
    }

    private String[] printedLines() {
        String text = output.toString(StandardCharsets.UTF_8).trim();
        return text.isEmpty() ? new String[0] : text.split("\\R");
    }

    private static Player player(String name, int points) {
        Player player = new Player(name);
        player.addPoints(points);
        return player;
    }

    @Test
    void emptyLeaderboardPrintsNothing() {
        new Leaderboard().printLeaderboard();

        assertEquals(0, printedLines().length);
    }

    @Test
    void singlePlayerIsPrintedWithNameAndScore() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.addPlayer(player("Kilian", 10));

        leaderboard.printLeaderboard();

        assertArrayEquals(new String[]{"Kilian - 10"}, printedLines());
    }

    @Test
    void playersArePrintedSortedByScoreDescending() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.addPlayer(player("Anna", 10));
        leaderboard.addPlayer(player("Ben", 30));
        leaderboard.addPlayer(player("Clara", 20));

        leaderboard.printLeaderboard();

        assertArrayEquals(
                new String[]{"Ben - 30", "Clara - 20", "Anna - 10"},
                printedLines());
    }

    @Test
    void playersWithEqualScoreKeepInsertionOrder() {
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.addPlayer(player("Anna", 10));
        leaderboard.addPlayer(player("Ben", 10));

        leaderboard.printLeaderboard();

        assertArrayEquals(new String[]{"Anna - 10", "Ben - 10"}, printedLines());
    }

    @Test
    void printLeaderboardReflectsScoreChangesAfterAdding() {
        Leaderboard leaderboard = new Leaderboard();
        Player anna = player("Anna", 10);
        Player ben = player("Ben", 20);
        leaderboard.addPlayer(anna);
        leaderboard.addPlayer(ben);

        anna.addPoints(50);
        leaderboard.printLeaderboard();

        assertArrayEquals(new String[]{"Anna - 60", "Ben - 20"}, printedLines());
    }
}
