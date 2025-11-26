package ru.netology.qa;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private final List<Player> players = new ArrayList<>();

    public void register(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }

        for (Player p : players) {
            if (p.getId() == player.getId()) {
                return;
            }
        }
        players.add(player);
    }

    public int round(String playerName1, String playerName2) {
        Player p1 = findByName(playerName1);
        Player p2 = findByName(playerName2);

        if (p1 == null) {
            throw new NotRegisteredException(playerName1 + " is not registered");
        }
        if (p2 == null) {
            throw new NotRegisteredException(playerName2 + " is not registered");
        }

        if (p1.getStrength() > p2.getStrength()) {
            return 1;
        }
        if (p1.getStrength() < p2.getStrength()) {
            return 2;
        }
        return 0;
    }

    private Player findByName(String name) {
        if (name == null) {
            return null;
        }
        for (Player player : players) {
            if (name.equals(player.getName())) {
                return player;
            }
        }
        return null;
    }

    public List<Player> getAllPlayers() {
        return new ArrayList<>(players);
    }
}