package game.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import game.model.Move;
import game.support.FakeDisplay;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class HumanPlayerTest {

    @ParameterizedTest
    @CsvSource({
        "К, ROCK", "к, ROCK", "K, ROCK", "k, ROCK",
        "Н, SCISSORS", "н, SCISSORS", "H, SCISSORS", "h, SCISSORS",
        "П, PAPER", "п, PAPER", "P, PAPER", "p, PAPER"
    })
    void acceptsCyrillicAndLatinLettersInAnyCase(String input, Move expected) {
        FakeDisplay display = new FakeDisplay(input);

        Optional<Move> move = new HumanPlayer(display).chooseMove();

        assertEquals(Optional.of(expected), move);
        assertEquals(0, display.invalidInputMessages);
    }

    @Test
    void invalidInputAsksAgainAndDoesNotEndTheTurn() {
        FakeDisplay display = new FakeDisplay("x", "", "камінь", "п");

        Optional<Move> move = new HumanPlayer(display).chooseMove();

        assertEquals(Optional.of(Move.PAPER), move);
        assertEquals(3, display.invalidInputMessages);
    }

    @ParameterizedTest
    @CsvSource({"стоп", "СТОП", "Stop", "stop", "'  stop  '"})
    void stopWordReturnsEmptyResultInAnyCase(String input) {
        FakeDisplay display = new FakeDisplay(input);

        assertTrue(new HumanPlayer(display).chooseMove().isEmpty());
    }
}
