package game.service;

import game.interfaces.GameDisplay;
import game.model.Move;
import game.model.RoundResult;

import java.util.Scanner;

/**
 * Реалізація GameDisplay для консолі (README, п. 2.2.4).
 * Це єдиний клас, який друкує в System.out і читає з клавіатури.
 */
public class ConsoleGameDisplay implements GameDisplay {

    private final Scanner scanner;
    private String playerName = "Ви";

    public ConsoleGameDisplay(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void showCountdown() {
        System.out.println();
        System.out.println("Камінь, ножиці, папір, раз, два, три!");
    }

    @Override
    public String askPlayerName() {
        System.out.print("Введіть ваше ім'я: ");
        if (!scanner.hasNextLine()) {
            return "Гравець";
        }
        return scanner.nextLine();
    }

    @Override
    public void showInvalidName() {
        System.out.println("Ім'я не може бути порожнім, введіть ще раз");
    }

    @Override
    public void showWelcome(String playerName) {
        this.playerName = playerName;
        System.out.println("Вітаємо, " + playerName + "! Гра до 3 перемог.");
    }

    @Override
    public String askMove() {
        System.out.print("Ваш вибір: К (Камінь), Н (Ножиці), П (Папір) або \"стоп\": ");
        if (!scanner.hasNextLine()) {
            // Введення закінчилось (наприклад, Ctrl+D): вважаємо це виходом з гри.
            return "стоп";
        }
        return scanner.nextLine();
    }

    @Override
    public void showInvalidInput() {
        System.out.println("Невірний вибір, введіть К (Камінь), Н (Ножиці) або П (Папір), введіть ще раз");
    }

    @Override
    public void showRound(Move human, Move computer, RoundResult result) {
        System.out.println("Ви: " + human.getTitle() + " | Комп'ютер: " + computer.getTitle());
        switch (result) {
            case HUMAN_WIN:
                System.out.println("Ви виграли раунд!");
                break;
            case COMPUTER_WIN:
                System.out.println("Комп'ютер виграв раунд.");
                break;
            case DRAW:
                System.out.println("Нічия! Раунд переграється.");
                break;
        }
    }

    @Override
    public void showScore(int humanWins, int computerWins) {
        System.out.println("Рахунок: " + playerName + " " + humanWins + " : " + computerWins + " Комп'ютер");
    }

    @Override
    public void showFinalResult(boolean humanWon) {
        System.out.println();
        if (humanWon) {
            System.out.println("Вітаємо, " + playerName + "! Ви перемогли в грі!");
        } else {
            System.out.println(playerName + ", гру виграв комп'ютер.");
        }
    }
}
