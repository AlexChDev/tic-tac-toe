package ch.supsi.tictactoe.backend.model;


import ch.supsi.tictactoe.backend.interfaces.GameInterface;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
public class LogicGame implements Serializable {
    private final GameInterface game;
    private  char userSymbol;
    private String userColor;
    private String computerColor;
    private  char computerSymbol;
    private int[] bestMove;
    private boolean userMoveFlag;
    public LogicGame(GameInterface game, char userSymbol, char computerSymbol) {
        this.game = game;
        this.userSymbol = userSymbol;
        this.computerSymbol = computerSymbol;
    }
    public GameInterface getGame() {
        return game;
    }


    public char getUserSymbol() {
        return userSymbol;
    }

    public String getUserColor() {
        return userColor;
    }

    public void setUserColor(String userColor) {
        this.userColor = userColor;
    }

    public void setComputerColor(String computerColor) {
        this.computerColor = computerColor;
    }

    public String getComputerColor() {
        return computerColor;
    }

    public char getComputerSymbol() {
        return computerSymbol;
    }
    public boolean userMove(int row, int col) {
        if (game.isValidMove(row, col)) {
            game.makeMove(row, col, userSymbol);
            game.checkForWinner(row, col, userSymbol);
            userMoveFlag = true;
            return true;
        } else {
            System.out.println("Invalid move. Please try again.");
            userMoveFlag = false;
            return false;
        }
    }

    public boolean isUserMoveFlag() {
        return userMoveFlag;
    }

    public void setUserSymbol(char userSymbol) {
        this.userSymbol = userSymbol;
    }

    public void setComputerSymbol(char computerSymbol) {
        this.computerSymbol = computerSymbol;
    }

    public void computerMove() {
        this.bestMove = minimax(game, computerSymbol, 0);
        game.makeMove(bestMove[0], bestMove[1], computerSymbol);
        game.checkForWinner(bestMove[0], bestMove[1], computerSymbol);
    }

    public int[] getBestMove() {
        return bestMove;
    }

    private int[] minimax(GameInterface game, char symbol, int depth) {
        int bestScore = (symbol == computerSymbol) ? Integer.MIN_VALUE : Integer.MAX_VALUE;
        int currentScore;
        int bestRow = -1;
        int bestCol = -1;
        if (depth >= 9 || game.isGameOver()) {
            return new int[] {bestRow, bestCol, (game.getWinner() == computerSymbol) ? 1 : (game.getWinner() == ' ' ? 0 : -1)};
        }
        for (int[] move : getAvailableMoves(game)) {
            int row = move[0];
            int col = move[1];
            game.makeMove(row, col, symbol);
            game.checkForWinner(row, col, symbol);
            char nextSymbol = (symbol == computerSymbol) ? userSymbol : computerSymbol;
            currentScore = minimax(game, nextSymbol, depth + 1)[2];
            game.undoMove(row, col);
            if ((symbol == computerSymbol && currentScore > bestScore) || (symbol == userSymbol && currentScore < bestScore)) {
                bestScore = currentScore;
                bestRow = row;
                bestCol = col;
            }
        }
        return new int[] {bestRow, bestCol, bestScore};
    }
    public char getWinner() {
        return game.getWinner();
    }
    private List<int[]> getAvailableMoves(GameInterface game) {
        List<int[]> availableMoves = new ArrayList<>();
        for (int row = 0; row < GameInterface.BOARD_SIZE; row++) {
            for (int col = 0; col < GameInterface.BOARD_SIZE; col++) {
                if (game.getCell(row, col) == ' ') {
                    availableMoves.add(new int[]{row, col});
                }
            }
        }
        return availableMoves;
    }
}