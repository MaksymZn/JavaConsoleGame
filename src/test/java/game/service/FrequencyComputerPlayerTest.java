package game.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import game.model.Move;
import java.util.EnumSet;
import java.util.Random;
import java.util.Set;
import org.junit.jupiter.api.Test;

class FrequencyComputerPlayerTest {

    @Test
    void firstMoveIsRandomButAlwaysPresent() {
        Set<Move> seen = EnumSet.noneOf(Move.class);
        for (int seed = 0; seed < 100; seed++) {
            FrequencyComputerPlayer computer = new FrequencyComputerPlayer(new Random(seed));
            seen.add(computer.chooseMove().orElseThrow());
        }
        // За 100 різних seed мають траплятися всі три ходи.
        assertEquals(EnumSet.allOf(Move.class), seen);
    }

    @Test
    void beatsTheMostFrequentHumanMove() {
        FrequencyComputerPlayer computer = new FrequencyComputerPlayer(new Random(1));
        computer.rememberOpponentMove(Move.ROCK);
        computer.rememberOpponentMove(Move.ROCK);
        computer.rememberOpponentMove(Move.SCISSORS);

        assertEquals(Move.PAPER, computer.chooseMove().orElseThrow());
    }

    @Test
    void followsChangeInHumanHabits() {
        FrequencyComputerPlayer computer = new FrequencyComputerPlayer(new Random(1));
        computer.rememberOpponentMove(Move.ROCK);
        assertEquals(Move.PAPER, computer.chooseMove().orElseThrow());

        computer.rememberOpponentMove(Move.SCISSORS);
        computer.rememberOpponentMove(Move.SCISSORS);
        assertEquals(Move.ROCK, computer.chooseMove().orElseThrow());
    }

    @Test
    void tieInFrequenciesGivesRandomMoveNotAlwaysTheSame() {
        Set<Move> seen = EnumSet.noneOf(Move.class);
        for (int seed = 0; seed < 100; seed++) {
            FrequencyComputerPlayer computer = new FrequencyComputerPlayer(new Random(seed));
            computer.rememberOpponentMove(Move.ROCK);
            computer.rememberOpponentMove(Move.PAPER);
            seen.add(computer.chooseMove().orElseThrow());
        }
        assertTrue(seen.size() > 1, "при рівних частотах вибір має бути випадковим");
    }
}
