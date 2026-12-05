package game.service;

import game.interfaces.Player;
import game.model.Move;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

/**
 * Комп'ютер з частотним алгоритмом (README, п. 1.3.3 і 2.2.2).
 * Рахує, скільки разів людина обрала кожен об'єкт, і ставить те,
 * що б'є найчастіший вибір. Якщо історії ще немає або кілька
 * варіантів обрані однаково часто, обирає випадково.
 */
public class FrequencyComputerPlayer implements Player {

    // Скільки разів людина обрала кожен хід.
    private final Map<Move, Integer> opponentMoveCounts = new EnumMap<>(Move.class);
    private final Random random;

    public FrequencyComputerPlayer(Random random) {
        this.random = random;
        for (Move move : Move.values()) {
            opponentMoveCounts.put(move, 0);
        }
    }

    @Override
    public Optional<Move> chooseMove() {
        Move mostFrequent = findSingleMostFrequentMove();

        if (mostFrequent == null) {
            // Перший раунд або нічия в частотах: випадковий хід.
            return Optional.of(randomMove());
        }

        return Optional.of(moveThatBeats(mostFrequent));
    }

    @Override
    public void rememberOpponentMove(Move move) {
        opponentMoveCounts.put(move, opponentMoveCounts.get(move) + 1);
    }

    /**
     * Шукає хід, який людина обирала найчастіше.
     * Повертає null, якщо історії немає або лідерів кілька.
     */
    private Move findSingleMostFrequentMove() {
        Move best = null;
        int bestCount = 0;
        boolean tie = false;

        for (Move move : Move.values()) {
            int count = opponentMoveCounts.get(move);
            if (count > bestCount) {
                best = move;
                bestCount = count;
                tie = false;
            } else if (count == bestCount && count > 0) {
                tie = true;
            }
        }

        return tie ? null : best;
    }

    /**
     * Знаходить хід, який перемагає заданий, через Move.beats().
     */
    private Move moveThatBeats(Move target) {
        for (Move move : Move.values()) {
            if (move.beats(target)) {
                return move;
            }
        }
        throw new IllegalStateException("Немає ходу, що б'є " + target);
    }

    private Move randomMove() {
        Move[] moves = Move.values();
        return moves[random.nextInt(moves.length)];
    }
}
