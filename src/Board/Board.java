package Board;

public class Board {

    private final int rows;
    private final int cols;
    private final CellState[][] grid;

    public Board(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new CellState[rows][cols];
        initialize();
    }

    private void initialize() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                grid[i][j] = CellState.DEAD;
            }
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public CellState getCell(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            return CellState.DEAD;
        }
        return grid[row][col];
    }

    public void setCell(int row, int col, CellState state) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            grid[row][col] = state;
        }
    }

    public void printBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(grid[i][j] == CellState.ALIVE ? "@ " : "- ");
            }
            System.out.println();
        }
    }
}