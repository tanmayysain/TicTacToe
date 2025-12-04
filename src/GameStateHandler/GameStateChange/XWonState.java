package GameStateHandler.GameStateChange;

import GameStateHandler.Context.GameContext;
import GameStateHandler.GameState;
import Utils.Player;

public class XWonState implements GameState {
    @Override
    public void next(GameContext context, Player player, boolean hasWon) {

    }

    @Override
    public boolean isGameOver() {
        return true;
    }
}
