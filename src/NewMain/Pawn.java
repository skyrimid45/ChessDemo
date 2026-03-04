/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NewMain;

/**
 *
 * @author brown
 */
public class Pawn extends Piece {

    private boolean firstMove = true;

    public Pawn(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean canMoveTo(int x, int y) {
        int dx = x - getX();
        int dy = y - getY();
        if (dx == 0 && dy == -1) {
            return true;
        }
        if (firstMove && dx == 0 && dy == -2) {
            return true;
        }
        return false;
    }

    @Override
    public boolean moveTo(int x, int y) {
        boolean result = super.moveTo(x, y);
        if (result) {
            firstMove = false;
        }
        return result;
    }
}
