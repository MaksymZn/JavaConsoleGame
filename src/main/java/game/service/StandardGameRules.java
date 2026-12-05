package game.service;

import game.interfaces.GameRules;
import game.model.Move;
import game.model.RoundResult;

/**
 * Стандартні правила (README, п. 1.1 і 1.2): гра до 3 перемог.
 */
public class StandardGameRules implements GameRules {

    // Скільки перемог потрібно, щоб виграти гру. За скоупом не налаштовується.
    private static final int WINS_TO_FINISH = 3;

    @Override
    public RoundResult determineRoundResult(Move human, Move computer) {
        if (human == computer) {
            return RoundResult.DRAW;
        }
        if (human.beats(computer)) {
            return RoundResult.HUMAN_WIN;
        }
        return RoundResult.COMPUTER_WIN;
    }

    @Override
    public boolean isGameOver(int humanWins, int computerWins) {
        return humanWins >= WINS_TO_FINISH || computerWins >= WINS_TO_FINISH;
    }
}
