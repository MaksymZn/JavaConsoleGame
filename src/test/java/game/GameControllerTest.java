package game;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import game.model.Move;
import game.model.RoundResult;
import game.service.StandardGameRules;
import game.support.FakeDisplay;
import game.support.ScriptedPlayer;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Перевіряє ігровий цикл без консолі і Scanner: усе підставляється через конструктор. */
class GameControllerTest {

    private GameController controller(ScriptedPlayer human, ScriptedPlayer computer, FakeDisplay display) {
        return new GameController(human, computer, new StandardGameRules(), display);
    }

    @Test
    void humanWinsAfterThreeRoundWins() {
        ScriptedPlayer human = new ScriptedPlayer(Move.ROCK, Move.ROCK, Move.ROCK);
        ScriptedPlayer computer = new ScriptedPlayer(Move.SCISSORS, Move.SCISSORS, Move.SCISSORS);
        FakeDisplay display = new FakeDisplay();

        controller(human, computer, display).play();

        assertEquals(Boolean.TRUE, display.finalHumanWon);
        assertEquals(3, display.rounds.size());
        assertArrayEquals(new int[] {3, 0}, display.scores.get(2));
    }

    @Test
    void computerWinsAfterThreeRoundWins() {
        ScriptedPlayer human = new ScriptedPlayer(Move.ROCK, Move.ROCK, Move.ROCK);
        ScriptedPlayer computer = new ScriptedPlayer(Move.PAPER, Move.PAPER, Move.PAPER);
        FakeDisplay display = new FakeDisplay();

        controller(human, computer, display).play();

        assertEquals(Boolean.FALSE, display.finalHumanWon);
        assertArrayEquals(new int[] {0, 3}, display.scores.get(2));
    }

    @Test
    void drawDoesNotChangeScoreAndRoundIsReplayed() {
        ScriptedPlayer human = new ScriptedPlayer(Move.ROCK, Move.ROCK, Move.ROCK, Move.ROCK, Move.ROCK);
        ScriptedPlayer computer = new ScriptedPlayer(Move.ROCK, Move.SCISSORS, Move.ROCK, Move.SCISSORS, Move.SCISSORS);
        FakeDisplay display = new FakeDisplay();

        controller(human, computer, display).play();

        assertEquals(List.of(
                RoundResult.DRAW, RoundResult.HUMAN_WIN, RoundResult.DRAW,
                RoundResult.HUMAN_WIN, RoundResult.HUMAN_WIN),
            display.rounds);
        assertArrayEquals(new int[] {0, 0}, display.scores.get(0));
        assertArrayEquals(new int[] {1, 0}, display.scores.get(1));
        assertArrayEquals(new int[] {1, 0}, display.scores.get(2));
        assertEquals(Boolean.TRUE, display.finalHumanWon);
    }

    @Test
    void quittingBeforeThreeWinsIsALoss() {
        ScriptedPlayer human = new ScriptedPlayer(Move.ROCK, Move.ROCK).thenStop();
        ScriptedPlayer computer = new ScriptedPlayer(Move.SCISSORS, Move.SCISSORS, Move.SCISSORS);
        FakeDisplay display = new FakeDisplay();

        controller(human, computer, display).play();

        assertEquals(Boolean.FALSE, display.finalHumanWon);
        assertEquals(2, display.rounds.size(), "раунд зі \"стоп\" не зараховується");
    }

    @Test
    void eachPlayerLearnsOpponentMoveAfterEveryRound() {
        ScriptedPlayer human = new ScriptedPlayer(Move.ROCK, Move.PAPER, Move.PAPER, Move.PAPER);
        ScriptedPlayer computer = new ScriptedPlayer(Move.PAPER, Move.ROCK, Move.ROCK, Move.ROCK);
        FakeDisplay display = new FakeDisplay();

        controller(human, computer, display).play();

        assertEquals(List.of(Move.ROCK, Move.PAPER, Move.PAPER, Move.PAPER), computer.remembered);
        assertEquals(List.of(Move.PAPER, Move.ROCK, Move.ROCK, Move.ROCK), human.remembered);
        assertEquals(4, display.countdowns);
    }
}
