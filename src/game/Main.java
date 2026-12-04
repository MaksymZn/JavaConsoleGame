package game;

import java.util.Random;
import java.util.Scanner;

/**
 * Точка входу. Тільки тут створюються конкретні класи (README, п. 2.1, DIP).
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");

        GameDisplay display = new ConsoleGameDisplay(scanner);
        Player human = new HumanPlayer(display);
        Player computer = new FrequencyComputerPlayer(new Random());
        GameRules rules = new StandardGameRules();

        GameController controller = new GameController(human, computer, rules, display);
        controller.play();
    }
}
