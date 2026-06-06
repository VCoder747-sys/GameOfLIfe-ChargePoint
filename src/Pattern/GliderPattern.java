package Pattern;
import Board.Board;
import Board.CellState;

public class GliderPattern implements PatternStrategy{
    @Override
    public void initialize(Board board) {

        int midRow = board.getRows() / 2;
        int midCol = board.getCols() / 2;

        board.setCell(midRow - 2, midCol, CellState.ALIVE);
        board.setCell(midRow - 1, midCol + 1, CellState.ALIVE);

        board.setCell(midRow, midCol - 1, CellState.ALIVE);
        board.setCell(midRow, midCol, CellState.ALIVE);
        board.setCell(midRow, midCol + 1, CellState.ALIVE);
    }
}
