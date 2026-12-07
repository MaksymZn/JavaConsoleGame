package game.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import game.interfaces.GameRules;
import game.model.Move;
import game.model.RoundResult;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class StandardGameRulesTest {

    private final GameRules rules = new StandardGameRules();

    @ParameterizedTest
    @CsvSource({
        "ROCK, SCISSORS",
        "SCISSORS, PAPER",
        "PAPER, ROCK"
    })
    void humanWinsWhenHisMoveBeatsComputerMove(Move human, Move computer) {
        assertEquals(RoundResult.HUMAN_WIN, rules.determineRoundResult(human, computer));
    }

    @ParameterizedTest
    @CsvSource({
        "SCISSORS, ROCK",
        "PAPER, SCISSORS",
        "ROCK, PAPER"
    })
    void humanLosesWhenComputerMoveBeatsHis(Move human, Move computer) {
        assertEquals(RoundResult.COMPUTER_WIN, rules.determineRoundResult(human, computer));
    }

    @Test
    void sameMovesGiveDraw() {
        for (Move move : Move.values()) {
            assertEquals(RoundResult.DRAW, rules.determineRoundResult(move, move));
        }
    }

    @Test
    void gameIsNotOverBeforeThreeWins() {
        assertFalse(rules.isGameOver(0, 0));
        assertFalse(rules.isGameOver(2, 0));
        assertFalse(rules.isGameOver(2, 2));
        assertFalse(rules.isGameOver(0, 2));
    }

    @Test
    void gameIsOverWhenSomeoneHasThreeWins() {
        assertTrue(rules.isGameOver(3, 0));
        assertTrue(rules.isGameOver(2, 3));
        assertTrue(rules.isGameOver(0, 3));
    }
}
