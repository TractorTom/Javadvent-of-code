package fr.tbarthelemy.aoc.common.matrix;

public class Position {
    private int row;
    private int col;

    public Position(Position position) {
        this.row = position.row;
        this.col = position.col;
    }

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public Position(int[] position) {
        this.row = position[0];
        this.col = position[1];
    }

    public int row() {
        return this.row;
    }

    public int col() {
        return this.col;
    }

    public void goUp() {
        this.row = this.row - 1;
    }
    public void goDown() {
        this.row = this.row + 1;
    }
    public void goLeft() {
        this.col = this.col - 1;
    }
    public void goRight() {
        this.col = this.col + 1;
    }
}
