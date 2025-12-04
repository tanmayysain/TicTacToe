package PlayerStrategy.GamePlayerStrategy;

import PlayerStrategy.PlayerStrategy;
import Utils.Board;
import Utils.Position;
import java.util.Scanner;

public class GamePlayerStrategy implements PlayerStrategy {
    private final Scanner scanner;
    private final String playerName;
    public GamePlayerStrategy(String playerName) {
        this.playerName = playerName;
        this.scanner = new Scanner(System.in);
    }
    @Override
    public Position makeMove(Board board) {

        while (true){
            System.out.printf("%s, enter your move (row [0-2] and column [0-2]): ", playerName);
            try{
                int row = scanner.nextInt();
                int col = scanner.nextInt();
                Position move = new Position(row,col);

                if(board.isValidMove(move)){
                    return move;
                }
            }
            catch (Exception ex){
                 System.out.println("Invalid input. Please enter the row and column as numbers.");
                 scanner.nextLine();
            }
        }
    }
}
