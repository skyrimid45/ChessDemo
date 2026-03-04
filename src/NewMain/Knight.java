/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NewMain;

/**
 *
 * @author brown
 */
public class Knight extends Piece {
    public Knight(int x, int y) {
        super(x, y);
    }

    @Override
    public boolean canMoveTo(int x, int y) {
        int dx = Math.abs(x - getX());
        int dy = Math.abs(y - getY());
        return (dx == 2 && dy == 1) || (dx == 1 && dy == 2);
    }
}
