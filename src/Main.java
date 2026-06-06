import Board.Board;
import Engine.GameEngine;
import Pattern.GliderPattern;
import Pattern.PatternStrategy;

public class Main {

    public static void main(String[] args)  {
        int size = 25;
        Board board = new Board(size, size);
        PatternStrategy strategy = new GliderPattern();
        strategy.initialize(board);;
        GameEngine engine = new GameEngine();
        for (int gen = 0; gen <50; gen++) {
            System.out.println("\nGeneration : " + gen);
            board.printBoard();
            board = engine.nextGeneration(board);
        }
    }
}
