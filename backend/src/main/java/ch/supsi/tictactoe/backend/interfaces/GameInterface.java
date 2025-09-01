package ch.supsi.tictactoe.backend.interfaces;

public interface GameInterface {
    int BOARD_SIZE = 3;
    char[][] getBoard();
    char getCell(int row, int col);
    boolean isGameOver();
    char getWinner();
    boolean isBoardFull();
    boolean isValidMove(int row, int col);
    void makeMove(int row, int col, char symbol);
    void checkForWinner(int row, int col, char symbol);

    void undoMove(int row, int col);

}
