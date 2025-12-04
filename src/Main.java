import Controller.GameController.TicTacToeGame;
import PlayerStrategy.GamePlayerStrategy.GamePlayerStrategy;
import PlayerStrategy.PlayerStrategy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PlayerStrategy playerXStrategy = new GamePlayerStrategy("Player X");
        PlayerStrategy playerOStrategy = new GamePlayerStrategy("Player O");
        TicTacToeGame game = new TicTacToeGame(playerXStrategy, playerOStrategy, 3, 3);
        game.play();
    }
}