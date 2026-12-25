package com.jmatrix.fun.game;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TicTacToe {
    private static char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};
    private static char currentPlayer = 'X';

    public static void play(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean gameEnded = false;
        int moves = 0;

        System.out.println("Welcome to Tic-Tac-Toe!");

        while (!gameEnded) {
            printBoard();
            int slot = getPlayerMove(scanner);

            board[slot - 1] = currentPlayer;
            moves++;

            if (checkWin()) {
                printBoard();
                System.out.println("Player " + currentPlayer + " wins!");
                gameEnded = true;
            } else if (moves == 9) {
                printBoard();
                System.out.println("It's a draw!");
                gameEnded = true;
            } else {
                // Switch players
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
        scanner.close();
    }

    private static void printBoard() {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

    private static int getPlayerMove(Scanner scanner) {
        while (true) {
            System.out.print("Player " + currentPlayer + ", enter a slot number (1-9): ");
            try {
                int slot = scanner.nextInt();
                if (slot < 1 || slot > 9) {
                    System.out.println("Invalid input. Choose a number between 1 and 9.");
                } else if (board[slot - 1] == 'X' || board[slot - 1] == 'O') {
                    System.out.println("Slot already taken. Choose another one.");
                } else {
                    return slot;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next(); // Clear the invalid input
            }
        }
    }

    private static boolean checkWin() {
        int[][] winConditions = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Rows
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Columns
                {0, 4, 8}, {2, 4, 6}             // Diagonals
        };

        for (int[] condition : winConditions) {
            if (board[condition[0]] == currentPlayer &&
                    board[condition[1]] == currentPlayer &&
                    board[condition[2]] == currentPlayer) {
                return true;
            }
        }
        return false;
    }
}