package game.service;

import game.interfaces.GameDisplay;

/**
 * Запитує ім'я гравця через GameDisplay (SRP: лише ім'я, не ігровий цикл).
 * Не працює зі Scanner: введення дає реалізація GameDisplay (DIP).
 */
public class PlayerNamePrompter {

    private final GameDisplay display;

    public PlayerNamePrompter(GameDisplay display) {
        this.display = display;
    }

    /**
     * Повторює запит, доки ім'я не буде непорожнім.
     * Після успіху вітає гравця; консольна реалізація запам'ятовує ім'я для рахунку.
     */
    public String prompt() {
        while (true) {
            String input = display.askPlayerName();
            if (input != null && !input.isBlank()) {
                String name = input.trim();
                display.showWelcome(name);
                return name;
            }
            display.showInvalidName();
        }
    }
}
