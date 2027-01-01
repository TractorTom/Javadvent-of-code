package fr.tbarthelemy.aoc.common.map;

import fr.tbarthelemy.aoc.common.direction.Direction;
import fr.tbarthelemy.aoc.common.matrix.Matrix;

import java.util.*;

public class GraphMap extends Matrix<Character> {

    static final char OBSTACLE = '#';
    public static final Map<Direction, Boolean> candidatesDirectionList = new EnumMap<>(Direction.class);

    public GraphMap(Matrix<Character> grid) {
        super(grid);
    }

    public GraphMap(String[] grid) {
        super(Matrix.fromStrings(grid));
    }

    public Matrix<Integer> fillDistanceMatrix(int[] start) {
        return this.fillDistanceMatrix(false, start, new int[2]);
    }

    Matrix<Integer> fillDistanceMatrix(boolean stopAsPosition, int[] start, int[] stop) {
        Matrix<Integer> distanceMatrix = new Matrix<Integer>(-1, this.nrow(), this.ncol());
        Matrix<Boolean> visited = new Matrix<Boolean>(false, this.nrow(), this.ncol());
        Matrix<Integer> positionToBeVisited = new Matrix<Integer>(-1, this.nrow(), this.ncol());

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
            distanceMatrix.setValue(currentPosition, nbMouvements.get(idPosition));
            visited.setValue(currentPosition, true);

            initCandidatesList();
            fillCandidatesList(currentPosition);
            for (Direction direction : Direction.values()) {
                if (Boolean.TRUE.equals(candidatesDirectionList.get(direction))) {
                    position = direction.move(currentPosition);
                    if (Boolean.FALSE.equals(visited.getValue(position)) && positionToBeVisited.getValue(position) == -1) {
                        openPositions.add(position);
                        nbMouvements.add(nbMouvements.get(idPosition) + 1);
                        positionToBeVisited.setValue(position, nbMouvements.size() - 1);
                    }
                }
            }

            openPositions.remove(idPosition);
            nbMouvements.remove(idPosition);
        }

        return distanceMatrix;
    }

    public int computeDistance(int[] start, int[] stop){
        return fillDistanceMatrix(true, start, stop).getValue(stop);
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
        if (position[0] - 1 >= 0 && this.getValue(position[0] - 1, position[1]) != this.OBSTACLE) {
            candidatesDirectionList.put(Direction.UP, true);
        }
        if (position[0] + 1 < this.nrow() && this.getValue(position[0] + 1, position[1]) != this.OBSTACLE) {
            candidatesDirectionList.put(Direction.DOWN, true);
        }
        if (position[1] - 1 >= 0 && this.getValue(position[0], position[1] - 1) != this.OBSTACLE) {
            candidatesDirectionList.put(Direction.LEFT, true);
        }
        if (position[1] + 1 < this.ncol() && this.getValue(position[0], position[1] + 1) != this.OBSTACLE) {
            candidatesDirectionList.put(Direction.RIGHT, true);
        }
    }
}
