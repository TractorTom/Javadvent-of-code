package fr.tbarthelemy.aoc.y2026.day12;

import fr.tbarthelemy.aoc.common.direction.Direction;
import fr.tbarthelemy.aoc.common.map.GraphMap;
import fr.tbarthelemy.aoc.common.matrix.Matrix;

import java.util.EnumMap;
import java.util.Map;

import static fr.tbarthelemy.aoc.common.direction.Direction.*;

public class Room {
    final int size;
    final char type;
    final Matrix recursiveMode;
    final GraphMap mundaneMode;
    final int[] up;
    final int[] down;
    final int[] left;
    final int[] right;

    public Room(char type, Matrix recursiveMode, Matrix mundaneMode) {
        this.recursiveMode = recursiveMode;
        this.mundaneMode = new GraphMap(mundaneMode);
        this.size = this.recursiveMode.ncol();
        this.type = type;

        int middle = (size - 1) / 2;
        this.up = new int[] {0, middle};
        this.down = new int[] {size - 1, middle};
        this.left = new int[] {middle, 0};
        this.right = new int[] {middle, size - 1};
    }

    public Room(char type, String[] recursiveMode, String[] mundaneMode) {
        this.recursiveMode = new Matrix(recursiveMode);
        this.mundaneMode = new GraphMap(mundaneMode);
        this.size = this.recursiveMode.ncol();
        this.type = type;

        int middle = (size - 1) / 2;
        this.up = new int[] {0, middle};
        this.down = new int[] {size - 1, middle};
        this.left = new int[] {middle, 0};
        this.right = new int[] {middle, size - 1};
    }

    void display() {
        System.out.println("Room : " + this.type);
        System.out.println("Recursive mode : ");
        this.recursiveMode.display();
        System.out.println("Mundane mode : ");
        this.mundaneMode.display();

    }

    int[] getPosition(Direction direction) {
        if (direction == UP) {
            return this.up;
        } else if (direction == DOWN) {
            return this.down;
        } else if (direction == LEFT) {
            return this.left;
        } else if (direction == RIGHT) {
            return this.right;
        }
        return this.up;
    }

    Map<Direction, Map<Direction, Long>> solveMundane() {
        Map<Direction, Map<Direction, Long>> distance = new EnumMap<>(Direction.class);
        Map<Direction, Long> distanceOneDir;

        int[][] distanceMap;
        int[] position;

        for (Direction dir1 : Direction.values()) {
            distanceOneDir = new EnumMap<>(Direction.class);
            for (Direction dir2 : Direction.values()) {
                if (dir1 == dir2) {
                    distanceOneDir.put(dir2, -1L);
                } else {
                    distanceMap = this.mundaneMode.fillDistanceMatrix(this.getPosition(dir1));
                    position = this.getPosition(dir2);
                    distanceOneDir.put(dir2, (long) distanceMap[position[0]][position[1]]);
                }
            }
            distance.put(dir1, distanceOneDir);
        }
        return distance;
    }

}
