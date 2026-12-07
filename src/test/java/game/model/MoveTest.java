package game.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MoveTest {

    @Test
    void rockBeatsScissorsScissorsBeatPaperPaperBeatsRock() {
        assertTrue(Move.ROCK.beats(Move.SCISSORS));
        assertTrue(Move.SCISSORS.beats(Move.PAPER));
        assertTrue(Move.PAPER.beats(Move.ROCK));
    }

    @Test
    void moveDoesNotBeatItsWinnerOrItself() {
        assertFalse(Move.SCISSORS.beats(Move.ROCK));
        assertFalse(Move.PAPER.beats(Move.SCISSORS));
        assertFalse(Move.ROCK.beats(Move.PAPER));
        for (Move move : Move.values()) {
            assertFalse(move.beats(move), move + " не може бити сам себе");
        }
    }

    @Test
    void exactlyOneOfTwoDifferentMovesWins() {
        for (Move a : Move.values()) {
            for (Move b : Move.values()) {
                if (a != b) {
                    assertTrue(a.beats(b) ^ b.beats(a), a + " vs " + b);
                }
            }
        }
    }
}
