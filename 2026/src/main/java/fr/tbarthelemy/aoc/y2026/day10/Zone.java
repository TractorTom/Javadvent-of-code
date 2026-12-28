package fr.tbarthelemy.aoc.y2026.day10;

import fr.tbarthelemy.aoc.common.matrix.Matrix;

import java.util.*;

import static fr.tbarthelemy.aoc.common.matrix.Matrix.repeat;

public class Zone {
    Matrix matrix;
    int[] shelter;

    static Map<Direction, Boolean> candidatesDirectionList = new EnumMap<>(Direction.class);

    Zone(Matrix matrix) {
        this.matrix = matrix;
        this.shelter = new int[] {matrix.nrow() - 2, matrix.ncol() - 2};
    }

    Zone(Zone zone) {
        this.matrix = new Matrix(zone.matrix);
        this.shelter = new int[] {zone.nrow() - 2, zone.ncol() - 2};
    }

    boolean isNotFinished(int[] robotPosition) {
        return this.matrix.getValue(robotPosition) != 'S';
    }

    int[][] fillHeuristic(boolean part1) {
        int[][] heuristic = repeat(-1, this.nrow(), this.ncol());
        boolean[][] visited = repeat(false, this.nrow(), this.ncol());
        int[][] positionToBeVisited = repeat(-1, this.nrow(), this.ncol());

        int[] currentPosition = this.shelter.clone();
        List<Integer> nbMouvements = new ArrayList<>();
        nbMouvements.add(0);
        List<int[]> openPositions = new ArrayList<>();
        openPositions.add(currentPosition);

        int idPosition;
        int[] position;
        int[] start = {1, 1};

        while (!openPositions.isEmpty() && !(part1 && Arrays.equals(currentPosition, start))) {
            idPosition = getMinIndex(nbMouvements);
            currentPosition = openPositions.get(idPosition);
            heuristic[currentPosition[0]][currentPosition[1]] = nbMouvements.get(idPosition);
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

        return heuristic;
    }

    private int ncol() {
        return this.matrix.ncol();
    }

    private int nrow() {
        return this.matrix.nrow();
    }

    int getMinIndex(List<Integer> nbMouvements, List<int[]> robotsPosition) {
        int index = 0;
        int lowestScore = Integer.MAX_VALUE;
        int maxHeuristic;
        for (int k = 0; k < nbMouvements.size(); k++) {
            maxHeuristic = Math.abs(this.shelter[0] - robotsPosition.get(k)[0]) + Math.abs(this.shelter[1] - robotsPosition.get(k)[1]);
            if (nbMouvements.get(k) + maxHeuristic < lowestScore) {
                index = k;
                lowestScore = nbMouvements.get(k) + maxHeuristic;
            }
        }
        return index;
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

    public void fillCandidatesList(int[] robotPosition) {
        if (this.matrix.getValue(robotPosition[0] - 1, robotPosition[1]) != '#') {
            candidatesDirectionList.put(Direction.UP, true);
        }
        if (this.matrix.getValue(robotPosition[0] + 1, robotPosition[1]) != '#') {
            candidatesDirectionList.put(Direction.DOWN, true);
        }
        if (this.matrix.getValue(robotPosition[0], robotPosition[1] - 1) != '#') {
            candidatesDirectionList.put(Direction.LEFT, true);
        }
        if (this.matrix.getValue(robotPosition[0], robotPosition[1] + 1) != '#') {
            candidatesDirectionList.put(Direction.RIGHT, true);
        }
    }

    void display() {
        this.matrix.display();
    }
}
