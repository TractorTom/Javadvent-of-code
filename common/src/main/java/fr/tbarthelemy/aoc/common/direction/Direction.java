package fr.tbarthelemy.aoc.common.direction;

public enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT;

    public int[] move(int[] position) {
        if (this.equals(Direction.UP)) {
            return new int[] {position[0] - 1, position[1]};
        } else if (this.equals(Direction.DOWN)) {
            return new int[] {position[0] + 1, position[1]};
        } else if (this.equals(Direction.LEFT)) {
            return new int[] {position[0], position[1] - 1};
        } else if (this.equals(Direction.RIGHT)) {
            return new int[] {position[0], position[1] + 1};
        }
        return position;
    }
}
