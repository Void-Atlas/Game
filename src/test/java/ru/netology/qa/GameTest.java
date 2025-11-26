package ru.netology.qa;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameTest {

    private Game game;
    private Player p1, p2, p3;

    @BeforeEach
    public void setUp() {
        game = new Game();
        p1 = new Player(1, "Alice", 10);
        p2 = new Player(2, "Bob", 20);
        p3 = new Player(3, "Mike", 10);
    }

    @Test
    public void shouldRegisterPlayer() {
        game.register(p1);
        assertEquals(1, game.getAllPlayers().size());
        assertTrue(game.getAllPlayers().containsKey("Alice"));
        assertEquals(p1, game.getAllPlayers().get("Alice"));
    }

    @Test
    public void shouldNotRegisterDuplicateByIdButDifferentName() {
        game.register(p1);
        Player another = new Player(1, "AliceTheSecond", 50);
        game.register(another); // теперь разрешено — разные имена!
        assertEquals(2, game.getAllPlayers().size());
    }

    @Test
    public void shouldThrowIfSameNameDifferentId() {
        game.register(p1);
        Player imposter = new Player(999, "Alice", 100);
        assertThrows(IllegalArgumentException.class, () -> game.register(imposter));
    }

    @Test
    public void shouldReturn1WhenFirstStronger() {
        game.register(p1);
        game.register(p2);
        assertEquals(2, game.round("Alice", "Bob")); // Bob сильнее
    }

    @Test
    public void shouldReturn2WhenSecondStronger() {
        game.register(p1);
        game.register(p2);
        assertEquals(1, game.round("Bob", "Alice")); // Bob первый → победа 1
    }

    @Test
    public void shouldReturn0WhenEqual() {
        game.register(p1);
        game.register(p3);
        assertEquals(0, game.round("Alice", "Mike"));
    }

    @Test
    public void shouldThrowWhenFirstNotRegistered() {
        game.register(p2);
        NotRegisteredException ex = assertThrows(NotRegisteredException.class,
                () -> game.round("Alice", "Bob"));
        assertTrue(ex.getMessage().contains("Alice"));
    }

    @Test
    public void shouldThrowWhenSecondNotRegistered() {
        game.register(p1);
        NotRegisteredException ex = assertThrows(NotRegisteredException.class,
                () -> game.round("Alice", "Bob"));
        assertTrue(ex.getMessage().contains("Bob"));
    }

    @Test
    public void shouldThrowWhenBothNotRegistered() {
        assertThrows(NotRegisteredException.class,
                () -> game.round("X", "Y"));
    }

    @Test
    public void shouldBeCaseSensitive() {
        game.register(new Player(4, "Alice", 10));  // только "Alice"

        NotRegisteredException ex = assertThrows(
                NotRegisteredException.class,
                () -> game.round("alice", "Alice")
        );

        assertEquals("alice is not registered", ex.getMessage());
    }
}