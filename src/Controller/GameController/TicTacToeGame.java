package Controller.GameController;

import Controller.BoardGames;
import GameConstants.Symbol;
import GameStateHandler.Context.GameContext;
import GameStateHandler.GameState;
import GameStateHandler.GameStateChange.OWonState;
import GameStateHandler.GameStateChange.XWonState;
import PlayerStrategy.PlayerStrategy;
import Utils.Board;
import Utils.Player;
import Utils.Position;

public class TicTacToeGame implements BoardGames {
    private final Board board;
    private final Player playerX;
    private final Player playerO;
    private Player currentPlayer;
    private final GameContext gameContext;

    public TicTacToeGame (PlayerStrategy xStrategy, PlayerStrategy oStrategy, int row, int col){
        board = new Board(row, col);
        playerO = new Player(Symbol.O, oStrategy);
        playerX = new Player(Symbol.X, xStrategy);
        currentPlayer = playerX;
        gameContext = new GameContext();
    }
    @Override
    public void play() {
        do {
            board.printBoard();
            Position move = currentPlayer.getPlayerStrategy().makeMove(board);
            board.makeMove(move,currentPlayer.getSymbol());

            board.checkGameState(gameContext,currentPlayer);
            switchPlayers();
        }
        while (!gameContext.isGameOver());
        announceResult();
    }

    private void switchPlayers(){
        currentPlayer = (currentPlayer == playerX) ? playerO: playerX;
    }
    private void announceResult(){
        GameState state = gameContext.getCurrentState();
        board.printBoard();
        if (state instanceof XWonState) {
            System.out.println("Player X wins!");
        } else if (state instanceof OWonState) {
            System.out.println("Player O wins!");
        } else {
            System.out.println("It's a draw!");
        }
    }

}
