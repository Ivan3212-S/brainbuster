package de.brainbuster;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Leaderboard {

    private final List<Player> players = new ArrayList<>();

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void printLeaderboard() {

        players.stream()
                .sorted(Comparator.comparing(Player::getScore).reversed())
                .forEach(player ->
                        System.out.println(
                                player.getName()
                                        + " - "
                                        + player.getScore()));
    }
}