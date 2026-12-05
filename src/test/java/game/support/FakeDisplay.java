package game.support;

import game.interfaces.GameDisplay;
import game.model.Move;
import game.model.RoundResult;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Тестова реалізація GameDisplay: нічого не друкує і не читає з консолі.
 * Введення береться зі списку, усі виклики запам'ятовуються.
 */
public class FakeDisplay implements GameDisplay {

    private final Deque<String> inputs = new ArrayDeque<>();
    public int countdowns = 0;
    public int invalidInputMessages = 0;
    public final List<RoundResult> rounds = new ArrayList<>();
    public final List<int[]> scores = new ArrayList<>();
    public Boolean finalHumanWon = null;

    public FakeDisplay(String... inputs) {
        for (String input : inputs) {
            this.inputs.add(input);
        }
    }

    @Override
    public void showCountdown() {
        countdowns++;
    }

    @Override
    public String askMove() {
        if (inputs.isEmpty()) {
            throw new IllegalStateException("Тест не передбачив більше введення");
        }
        return inputs.poll();
    }

    @Override
    public void showInvalidInput() {
        invalidInputMessages++;
    }

    @Override
    public void showRound(Move human, Move computer, RoundResult result) {
        rounds.add(result);
    }

    @Override
    public void showScore(int humanWins, int computerWins) {
        scores.add(new int[] {humanWins, computerWins});
    }

    @Override
    public void showFinalResult(boolean humanWon) {
        finalHumanWon = humanWon;
    }
}
