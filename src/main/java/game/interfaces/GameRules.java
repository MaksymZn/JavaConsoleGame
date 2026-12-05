package game.interfaces;

import game.model.Move;
import game.model.RoundResult;

/**
 * Інтерфейс правил гри (README, п. 2.2.3).
 */
public interface GameRules {

    /** Визначає результат раунду за ходами людини і комп'ютера. */
    RoundResult determineRoundResult(Move human, Move computer);

    /** Перевіряє, чи хтось уже набрав потрібну кількість перемог. */
    boolean isGameOver(int humanWins, int computerWins);
}
