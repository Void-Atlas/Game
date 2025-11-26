package ru.netology.qa;

import java.util.HashMap;
import java.util.Map;

public class Game {

    private final Map<String, Player> players = new HashMap<>();

    public void register(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        if (player.getName() == null) {
            throw new IllegalArgumentException("Player name cannot be null");
        }

        Player existing = players.get(player.getName());
        if (existing != null) {
            if (existing.getId() == player.getId()) {
                return;
            } else {
                throw new IllegalArgumentException(
                        "Player with name '" + player.getName() + "' already exists with different id"
                );
            }
        }

        players.put(player.getName(), player);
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
        return players.get(name);
    }

    public Map<String, Player> getAllPlayers() {
        return new HashMap<>(players);
    }
}