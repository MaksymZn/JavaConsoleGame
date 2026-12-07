package game;

import game.interfaces.GameDisplay;
import game.interfaces.GameRules;
import game.interfaces.Player;
import game.service.ConsoleGameDisplay;
import game.service.FrequencyComputerPlayer;
import game.service.HumanPlayer;
import game.service.PlayerNamePrompter;
import game.service.StandardGameRules;

import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

/**
 * Збирач (assembler). Точка входу і єдине місце, де створюються конкретні
 * класи та передаються в GameController через конструктор (README, п. 2.1, DIP).
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        GameDisplay display = new ConsoleGameDisplay(scanner);
        // Ім'я зчитується до циклу гри. GameController про це не знає і не бачить Scanner.
        new PlayerNamePrompter(display).prompt();
        Player human = new HumanPlayer(display);
        Player computer = new FrequencyComputerPlayer(new Random());
        GameRules rules = new StandardGameRules();

        GameController controller = new GameController(human, computer, rules, display);
        controller.play();
    }
}
