/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NewMain;

import java.util.Scanner;

/**
 *
 * @author devin
 */
public class Game {

    private Board board;
    private Scanner scanner;

    public Game() {
        board = new Board();
        scanner = new Scanner(System.in);
    }

    public void start() {
    boolean isWhiteTurn = true;
    while (true) {
        board.printBoard();
        System.out.println((isWhiteTurn ? "White" : "Black") + " player's turn");
        System.out.println("Remeber white is the top and black is the bottom.");
        int x1 = readCoordinate("Enter origin x: ");
        int y1 = readCoordinate("Enter origin y: ");
        int x2 = readCoordinate("Enter destination x: ");
        int y2 = readCoordinate("Enter destination y: ");

        Piece piece = board.getPiece(x1, y1);
        if (piece != null && piece.canMoveTo(x2, y2) && board.movePiece(x1, y1, x2, y2)) {
            isWhiteTurn = !isWhiteTurn;
        } else {
            System.out.println("Invalid move, try again.");
        }
    }
}
   

   private int readCoordinate(String prompt) {
    int coordinate = -1;
    int boardSize = 8; 
    while (true) {
        System.out.print(prompt);
        try {
            coordinate = Integer.parseInt(scanner.nextLine());
            if (coordinate < 0 || coordinate >= boardSize) {
                System.out.println("Coordinate must be between 0 and " + (boardSize - 1) + ".");
                continue;
            }
            break;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input, please enter a number.");
        }
    }
    return coordinate;
}

}
