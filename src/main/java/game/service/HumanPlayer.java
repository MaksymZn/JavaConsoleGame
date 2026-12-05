package game.service;

import game.interfaces.GameDisplay;
import game.interfaces.Player;
import game.model.Move;

import java.util.Optional;

/**
 * Гравець-людина (README, п. 2.2.2).
 * Сам не працює з консоллю: отримує введення через GameDisplay.
 */
public class HumanPlayer implements Player {

    private final GameDisplay display;

    public HumanPlayer(GameDisplay display) {
        this.display = display;
    }

    @Override
    public Optional<Move> chooseMove() {
        // Питаємо, доки гравець не введе правильну букву або "стоп".
        // Невірне введення раунд не зараховує (README, п. 1.3.2).
        while (true) {
            String input = display.askMove().trim().toLowerCase();

            if (input.equals("стоп") || input.equals("stop")) {
                return Optional.empty();
            }

            Move move = parseMove(input);
            if (move != null) {
                return Optional.of(move);
            }

            display.showInvalidInput();
        }
    }

    /**
     * Перетворює букву на хід. Вхід уже у нижньому регістрі.
     * Кирилиця: к, н, п. Латиниця: k, h, p.
     * Повертає null, якщо буква невідома.
     */
    private Move parseMove(String input) {
        switch (input) {
            case "к":
            case "k":
                return Move.ROCK;
            case "н":
            case "h":
                return Move.SCISSORS;
            case "п":
            case "p":
                return Move.PAPER;
            default:
                return null;
        }
    }

    @Override
    public void rememberOpponentMove(Move move) {
        // Людина сама бачить хід комп'ютера на екрані, тут нічого не робимо.
    }
}
