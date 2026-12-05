package game.support;

import game.interfaces.Player;
import game.model.Move;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Optional;

/** Гравець зі заздалегідь заданими ходами. Порожній Optional означає "стоп". */
public class ScriptedPlayer implements Player {

    private final Deque<Optional<Move>> script = new ArrayDeque<>();
    public final List<Move> remembered = new ArrayList<>();

    public ScriptedPlayer(Move... moves) {
        for (Move move : moves) {
            script.add(Optional.of(move));
        }
    }

    /** Після всіх ходів гравець вводить "стоп". */
    public ScriptedPlayer thenStop() {
        script.add(Optional.empty());
        return this;
    }

    @Override
    public Optional<Move> chooseMove() {
        if (script.isEmpty()) {
            throw new IllegalStateException("Сценарій гравця закінчився");
        }
        return script.poll();
    }

    @Override
    public void rememberOpponentMove(Move move) {
        remembered.add(move);
    }
}
