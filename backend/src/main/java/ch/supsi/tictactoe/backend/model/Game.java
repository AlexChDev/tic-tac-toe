package ch.supsi.tictactoe.backend.model;



import ch.supsi.tictactoe.backend.interfaces.GameInterface;

import java.io.Serial;
import java.io.Serializable;

public class Game implements Serializable, GameInterface {
    @Serial
    private static final long serialVersionUID = -5149102821725795461L;
    private final char[][] board;
    private boolean gameOver;
    private char winner;

    public Game() {
        board = new char[][] {
                {' ', ' ', ' '},
                {' ', ' ', ' '},
                {' ', ' ', ' '}
        };
        gameOver = false;
        winner = ' ';
    }

    public void setBoard(char[][] newBoard) {
        if (newBoard.length == BOARD_SIZE && newBoard[0].length == BOARD_SIZE) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                System.arraycopy(newBoard[row], 0, board[row], 0, BOARD_SIZE);
            }
        }
    }

    @Override
    public char[][] getBoard() {
        return board;
    }

    @Override
    public char getCell(int row, int col) {
        return board[row][col];
    }

    @Override
    public boolean isGameOver() {
        return gameOver;
    }


    @Override
    public char getWinner() {
        return winner;
    }

    @Override
    public boolean isBoardFull() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public boolean isValidMove(int row, int col) {
        return !gameOver && board[row][col] == ' ';
    }

    @Override
    public void makeMove(int row, int col, char symbol) {
        if (isValidMove(row, col)) {
            board[row][col] = symbol;
        }
    }

    @Override
    public void undoMove(int row, int col) {
        if (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
            board[row][col] = ' ';
            gameOver = false;
            winner = ' ';
        }
    }



    @Override
    public void checkForWinner(int row, int col, char symbol) {
        // Check row
        if (board[row][0] == symbol && board[row][1] == symbol && board[row][2] == symbol) {
            winner = symbol;
            gameOver = true;
            return;
        }

        // Check column
        if (board[0][col] == symbol && board[1][col] == symbol && board[2][col] == symbol) {
            winner = symbol;
            gameOver = true;
            return;
        }

        // Check diagonals
        if (row == col && board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            winner = symbol;
            gameOver = true;
            return;
        }

        if (row + col == 2 && board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            winner = symbol;
            gameOver = true;
            return;
        }

        // Check for a draw
        boolean draw = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    draw = false;
                    break;
                }
            }
            if (!draw) {
                break;
            }
        }

        if (draw) {
            gameOver = true;
        }
    }
}
