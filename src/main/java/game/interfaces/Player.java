package game.interfaces;

import game.model.Move;

import java.util.Optional;

/**
 * Інтерфейс гравця (README, п. 2.2.2).
 * GameController працює тільки з цим інтерфейсом і не знає,
 * людина це чи комп'ютер (принцип DIP).
 */
public interface Player {

    /**
     * Повертає хід гравця.
     * Optional.empty() означає, що гравець ввів "стоп" і виходить з гри.
     */
    Optional<Move> chooseMove();

    /**
     * Повідомляє гравцю, що обрав суперник у минулому раунді.
     */
    void rememberOpponentMove(Move move);
}
