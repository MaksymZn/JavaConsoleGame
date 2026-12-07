package game;

import game.interfaces.GameDisplay;
import game.interfaces.GameRules;
import game.interfaces.Player;
import game.model.Move;
import game.model.RoundResult;

import java.util.Optional;

/**
 * Керує порядком раундів і рахує перемоги (README, п. 2.2.5).
 * Залежить лише від інтерфейсів Player, GameRules і GameDisplay (DIP).
 * Усі залежності приходять через конструктор.
 */
public class GameController {

    private final Player human;
    private final Player computer;
    private final GameRules rules;
    private final GameDisplay display;

    private int humanWins = 0;
    private int computerWins = 0;

    public GameController(Player human, Player computer, GameRules rules, GameDisplay display) {
        this.human = human;
        this.computer = computer;
        this.rules = rules;
        this.display = display;
    }

    /**
     * Запускає гру і грає раунди, доки хтось не набере 3 перемоги
     * або гравець не введе "стоп".
     */
    public void play() {
        while (!rules.isGameOver(humanWins, computerWins)) {
            display.showCountdown();

            // Комп'ютер обирає хід ДО того, як дізнається хід людини,
            // тому він не може "підглянути".
            Move computerMove = computer.chooseMove().orElseThrow();
            Optional<Move> humanChoice = human.chooseMove();

            if (humanChoice.isEmpty()) {
                // Вихід під час гри означає поразку (README, п. 1.3.2).
                display.showFinalResult(false);
                return;
            }
            Move humanMove = humanChoice.get();

            RoundResult result = rules.determineRoundResult(humanMove, computerMove);
            updateScore(result);

            // Кожен гравець запам'ятовує хід суперника.
            computer.rememberOpponentMove(humanMove);
            human.rememberOpponentMove(computerMove);

            display.showRound(humanMove, computerMove, result);
            display.showScore(humanWins, computerWins);
        }

        display.showFinalResult(humanWins > computerWins);
    }

    /** При нічиїй рахунок не змінюється, раунд просто переграється. */
    private void updateScore(RoundResult result) {
        if (result == RoundResult.HUMAN_WIN) {
            humanWins++;
        } else if (result == RoundResult.COMPUTER_WIN) {
            computerWins++;
        }
    }
}
