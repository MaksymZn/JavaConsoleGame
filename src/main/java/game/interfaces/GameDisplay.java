package game.interfaces;

import game.model.Move;
import game.model.RoundResult;

/**
 * Інтерфейс виводу і введення (README, п. 2.2.4).
 * Завдяки йому решта коду не знає, що гра саме консольна.
 */
public interface GameDisplay {

    /** Виводить лічилку "Камінь, ножиці, папір, раз, два, три!". */
    void showCountdown();

    /**
     * Зчитує один рядок з ім'ям гравця.
     * Порожній рядок означає, що ім'я ще не введено.
     */
    String askPlayerName();

    /** Повідомляє, що ім'я порожнє, і просить ввести ще раз. */
    void showInvalidName();

    /** Вітає гравця на початку гри. Реалізація запам'ятовує ім'я для подальших повідомлень. */
    void showWelcome(String playerName);

    /** Зчитує введення гравця і повертає його як рядок. */
    String askMove();

    /** Повідомляє про невірний вибір. */
    void showInvalidInput();

    /** Показує ходи обох гравців і результат раунду. */
    void showRound(Move human, Move computer, RoundResult result);

    /** Показує поточний рахунок. */
    void showScore(int humanWins, int computerWins);

    /** Показує переможця гри. */
    void showFinalResult(boolean humanWon);
}
