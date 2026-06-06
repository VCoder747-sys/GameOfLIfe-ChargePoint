package Engine;
import Board.CellState;
import Board.Board;

public class GameEngine {

    public Board nextGeneration(Board currentBoard) {

        Board nextBoard = new Board(currentBoard.getRows(), currentBoard.getCols());

        for (int i = 0; i < currentBoard.getRows(); i++) {
            for (int j = 0; j < currentBoard.getCols(); j++) {
                int liveNeighbors = countLiveNeighbors(currentBoard, i, j);
                CellState currentState = currentBoard.getCell(i, j);
                CellState nextState = findNextState(currentState, liveNeighbors);
                nextBoard.setCell(i, j, nextState);
            }
        }

        return nextBoard;
    }

    private int countLiveNeighbors(Board board, int row, int col) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                if (i == 0 && j == 0) {
                    continue;
                }
                if (board.getCell(row + i, col + j) == CellState.ALIVE) {
                    count++;
                }
            }
        }
        return count;
    }

    private CellState findNextState(CellState currentState, int liveNeighbors) {

        if (currentState == CellState.ALIVE) {
            if (liveNeighbors < 2) {
                return CellState.DEAD;
            }

            if (liveNeighbors == 2 || liveNeighbors == 3) {
                return CellState.ALIVE;
            }

            return CellState.DEAD;
        }

        return liveNeighbors == 3 ? CellState.ALIVE : CellState.DEAD;
    }
}