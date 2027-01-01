package fr.tbarthelemy.aoc.common.map;

import fr.tbarthelemy.aoc.common.direction.Direction;
import fr.tbarthelemy.aoc.common.matrix.Matrix;

import java.util.*;

public class GraphMap extends Matrix {

    final char obstacle;
    public static Map<Direction, Boolean> candidatesDirectionList = new EnumMap<>(Direction.class);

    public GraphMap(Matrix grid, char obstacle) {
        super(grid);
        this.obstacle = obstacle;
    }

    public GraphMap(char[][] grid, char obstacle) {
        super(grid);
        this.obstacle = obstacle;
    }

    public GraphMap(String[] grid, char obstacle) {
        super(grid);
        this.obstacle = obstacle;
    }

    public GraphMap(Matrix grid) {
        super(grid);
        this.obstacle = '#';
    }

    public GraphMap(char[][] grid) {
        super(grid);
        this.obstacle = '#';
    }

    public GraphMap(String[] grid) {
        super(grid);
        this.obstacle = '#';
    }

    public int[][] fillDistanceMatrix(int[] start) {
        return this.fillDistanceMatrix(false, start, new int[2]);
    }

    int[][] fillDistanceMatrix(boolean stopAsPosition, int[] start, int[] stop) {
        int[][] distanceMatrix = repeat(-1, this.nrow(), this.ncol());
        boolean[][] visited = repeat(false, this.nrow(), this.ncol());
        int[][] positionToBeVisited = repeat(-1, this.nrow(), this.ncol());

        int[] currentPosition = start;
        List<Integer> nbMouvements = new ArrayList<>();
        nbMouvements.add(0);
        List<int[]> openPositions = new ArrayList<>();
        openPositions.add(currentPosition);

        int idPosition;
        int[] position;

        while (!openPositions.isEmpty() && !(stopAsPosition && Arrays.equals(currentPosition, stop))) {
            idPosition = getMinIndex(nbMouvements);
            currentPosition = openPositions.get(idPosition);
            distanceMatrix[currentPosition[0]][currentPosition[1]] = nbMouvements.get(idPosition);
            visited[currentPosition[0]][currentPosition[1]] = true;

            initCandidatesList();
            fillCandidatesList(currentPosition);
            for (Direction direction : Direction.values()) {
                if (Boolean.TRUE.equals(candidatesDirectionList.get(direction))) {
                    position = direction.move(currentPosition);
                    if (!visited[position[0]][position[1]] && positionToBeVisited[position[0]][position[1]] == -1) {
                        openPositions.add(position);
                        nbMouvements.add(nbMouvements.get(idPosition) + 1);
                        positionToBeVisited[position[0]][position[1]] = nbMouvements.size() - 1;
                    }
                }
            }

            openPositions.remove(idPosition);
            nbMouvements.remove(idPosition);
        }

        return distanceMatrix;
    }

    public int computeDistance(int[] start, int[] stop){
        return fillDistanceMatrix(true, start, stop)[stop[0]][stop[1]];
    }

    int getMinIndex(List<Integer> nbMouvements) {
        int index = 0;
        int lowestScore = Integer.MAX_VALUE;
        for (int k = 0; k < nbMouvements.size(); k++) {
            if (nbMouvements.get(k) < lowestScore) {
                index = k;
                lowestScore = nbMouvements.get(k);
            }
        }
        return index;
    }

    public static void initCandidatesList() {
        for (Direction direction : Direction.values()) {
            candidatesDirectionList.put(direction, false);
        }
    }

    public void fillCandidatesList(int[] position) {
        if (position[0] - 1 >= 0 && this.getValue(position[0] - 1, position[1]) != this.obstacle) {
            candidatesDirectionList.put(Direction.UP, true);
        }
        if (position[0] + 1 < this.nrow() && this.getValue(position[0] + 1, position[1]) != this.obstacle) {
            candidatesDirectionList.put(Direction.DOWN, true);
        }
        if (position[1] - 1 >= 0 && this.getValue(position[0], position[1] - 1) != this.obstacle) {
            candidatesDirectionList.put(Direction.LEFT, true);
        }
        if (position[1] + 1 < this.ncol() && this.getValue(position[0], position[1] + 1) != this.obstacle) {
            candidatesDirectionList.put(Direction.RIGHT, true);
        }
    }
}
