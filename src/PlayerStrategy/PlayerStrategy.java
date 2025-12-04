package PlayerStrategy;

import Utils.Board;
import Utils.Position;

public interface PlayerStrategy {
    Position makeMove(Board board);
}
