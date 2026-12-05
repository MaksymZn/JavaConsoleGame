package game.model;

/**
 * Модель ходу: три об'єкти гри (README, п. 2.2.1).
 * Відповідальність (SRP): лише знати, який об'єкт який б'є.
 */
public enum Move {
    ROCK("Камінь"),
    SCISSORS("Ножиці"),
    PAPER("Папір");

    // Назва українською, щоб гарно виводити в консоль.
    private final String title;

    Move(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    /**
     * Чи перемагає цей хід хід суперника (README, п. 1.2):
     * камінь б'є ножиці, ножиці б'ють папір, папір б'є камінь.
     */
    public boolean beats(Move other) {
        switch (this) {
            case ROCK:
                return other == SCISSORS;
            case SCISSORS:
                return other == PAPER;
            case PAPER:
                return other == ROCK;
            default:
                return false;
        }
    }
}
