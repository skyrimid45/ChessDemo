/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NewMain;

/**
 *
 * @author brown
 */
public class Board {

    private final Piece[][] pieces;

    public Board() {
        pieces = new Piece[8][8];
        for (int i = 0; i < 8; i++) {
            pieces[1][i] = new Pawn(1, i);
            pieces[6][i] = new Pawn(6, i);
        }
        pieces[0][0] = new Rook(0, 0);
        pieces[0][7] = new Rook(0, 7);
        pieces[7][0] = new Rook(7, 0);
        pieces[7][7] = new Rook(7, 7);
        pieces[0][1] = new Knight(0, 1);
        pieces[0][6] = new Knight(0, 6);
        pieces[7][1] = new Knight(7, 1);
        pieces[7][6] = new Knight(7, 6);
        pieces[0][2] = new Bishop(0, 2);
        pieces[0][5] = new Bishop(0, 5);
        pieces[7][2] = new Bishop(7, 2);
        pieces[7][5] = new Bishop(7, 5);
        pieces[0][3] = new Queen(0, 3);
        pieces[7][3] = new Queen(7, 3);
        pieces[0][4] = new King(0, 4);
        pieces[7][4] = new King(7, 4);
    }

    public Piece getPiece(int x, int y) {
        return pieces[x][y];
    }

    public boolean movePiece(int x1, int y1, int x2, int y2) {
        Piece piece = getPiece(x1, y1);
        if (piece == null) {
            return false;
        }
        if (!piece.moveTo(x2, y2)) {
            return false;
        }
        pieces[x1][y1] = null;
        pieces[x2][y2] = piece;
        return true;
    }

    public void printBoard() {
    for (int i = 0; i < 8; i++) {
        System.out.print((i+0) + " "); // Print the row number
        for (int j = 0; j < 8; j++) {
            Piece piece = getPiece(i, j);
            if (piece == null) {
                System.out.print("- ");
            } else {
                System.out.print(piece.getClass().getSimpleName().charAt(0) + " ");
            }
        }
        System.out.println();
    }
    System.out.println("  0 1 2 3 4 5 6 7");
    System.out.println("Black pieces are at the bottom, White pieces are are at the top");
}
}
