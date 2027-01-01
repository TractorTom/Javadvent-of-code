package fr.tbarthelemy.aoc.y2026.day10;

import fr.tbarthelemy.aoc.common.direction.Direction;
import fr.tbarthelemy.aoc.common.map.GraphMap;

import java.util.*;

import static fr.tbarthelemy.aoc.common.matrix.Matrix.repeat;

public class Region {
    Zone[] zones;

    Region(Zone[] zones) {
        this.zones = zones;
    }

    long solvePart1() {
        long minInstructionNb = 0;
        for (Zone zone : this.zones) {
            minInstructionNb += zone.map.computeDistance(zone.shelter, new int[] {1, 1});
        }
        return minInstructionNb;
    }

    long solvePart2() {
        int nbZones = this.zones.length;

        List<Integer> nbMouvements = new ArrayList<>();
        nbMouvements.add(0);

        int[][] robotPosition = repeat(1, nbZones, 2);
        int idRobotPosition = 0;
        int[][][] heuristic = this.fillDistanceMatrix();

        List<int[][]> toVisitPositions = new ArrayList<>();
        List<int[][]> visitedPositions = new ArrayList<>();
        toVisitPositions.add(robotPosition);

        int[][] robotsPosition;

        while (isNotFinished(robotPosition)) {
            visitedPositions.add(robotPosition);
            initCandidatesList();
            this.fillCandidatesList(robotPosition);
            for (Direction direction : Direction.values()) {
                if (Boolean.TRUE.equals(GraphMap.candidatesDirectionList.get(direction))) {
                    robotsPosition = updateRobotPosition(robotPosition, direction);
                    updateState(robotsPosition, toVisitPositions, visitedPositions, nbMouvements, idRobotPosition);
                }
            }
            toVisitPositions.remove(idRobotPosition);
            nbMouvements.remove(idRobotPosition);
            idRobotPosition = getMinIndex(nbMouvements, toVisitPositions, heuristic);
            robotPosition = toVisitPositions.get(idRobotPosition);
        }
        return nbMouvements.get(idRobotPosition);
    }

    void updateState(int[][] robotsPosition, List<int[][]> toVisitPositions, List<int[][]> visitedPositions, List<Integer> nbMouvements, int idRobotPosition) {
        int indexInList;
        if (!isIn(visitedPositions, robotsPosition)) {
            indexInList = getIndex(toVisitPositions, robotsPosition);
            if (indexInList == -1) {
                toVisitPositions.add(robotsPosition);
                nbMouvements.add(nbMouvements.get(idRobotPosition) + 1);
            } else if (nbMouvements.get(indexInList) > nbMouvements.get(idRobotPosition) + 1){
                nbMouvements.set(indexInList, nbMouvements.get(idRobotPosition) + 1);
            }
        }
    }

    int[][][] fillDistanceMatrix() {
        int[][][] heuristic = new int[this.zones.length][this.nrow()][this.ncol()];
        for (int k = 0; k < this.zones.length; k++) {
            heuristic[k] = this.zones[k].map.fillDistanceMatrix(this.zones[k].shelter);
        }
        return heuristic;
    }

    static void initCandidatesList() {
        GraphMap.initCandidatesList();
    }

    void fillCandidatesList(int[][] robotPosition) {
        for (int k = 0; k < robotPosition.length; k++) {
            this.zones[k].map.fillCandidatesList(robotPosition[k]);
        }
    }

    int[][] updateRobotPosition(int[][] robotPosition, Direction direction) {
        int[][] newRobotsPosition = new int[robotPosition.length][2];
        int[] oneRobotPosition;
        for (int k = 0; k < robotPosition.length; k++) {
            oneRobotPosition = direction.move(robotPosition[k]);
            if (this.zones[k].map.getValue(oneRobotPosition) != '#') {
                newRobotsPosition[k][0] = oneRobotPosition[0];
                newRobotsPosition[k][1] = oneRobotPosition[1];
            } else {
                newRobotsPosition[k][0] = robotPosition[k][0];
                newRobotsPosition[k][1] = robotPosition[k][1];
            }
        }
        return newRobotsPosition;
    }

    int getIndex(List<int[][]> robotsPosition, int[][] robotPosition) {
        for (int k = 0; k < robotsPosition.size(); k++) {
            if (equals(robotPosition, robotsPosition.get(k))) {
                return k;
            }
        }
        return -1;
    }

    boolean isIn(List<int[][]> robotsPosition, int[][] robotPosition) {
        for (int[][] position : robotsPosition) {
            if (equals(robotPosition, position)) {
                return true;
            }
        }
        return false;
    }

    boolean equals(int[][] position1, int[][] position2) {
        for (int k = 0; k < position1.length; k++) {
            if (position1[k][0] != position2[k][0] || position1[k][1] != position2[k][1]) {
                return false;
            }
        }
        return true;
    }

    int getMaxHeuristic(int[][] position, int[][][] heuristic) {
        int maxHeuristic = 0;
        int heuristicZone;
        for (int j = 0; j < this.zones.length; j++) {
            heuristicZone = heuristic[j][position[j][0]][position[j][1]];
            maxHeuristic = Math.max(maxHeuristic, heuristicZone);
        }
        return maxHeuristic;
    }

    int getMinIndex(List<Integer> nbMouvements, List<int[][]> robotsPosition, int[][][] heuristic) {
        int index = 0;
        int lowestScore = Integer.MAX_VALUE;
        int maxHeuristic;
        for (int k = 0; k < nbMouvements.size(); k++) {
            maxHeuristic = getMaxHeuristic(robotsPosition.get(k), heuristic);
            if (maxHeuristic + nbMouvements.get(k) < lowestScore) {
                index = k;
                lowestScore = maxHeuristic + nbMouvements.get(k);
            }
        }
        return index;
    }

    private int nrow() {
        return this.zones[0].map.nrow();
    }
    private int ncol() {
        return this.zones[0].map.ncol();
    }

    void display() {
        System.out.println("Ma région :");
        for (Zone zone : this.zones) {
            System.out.println("Nouvelle zone : ");
            zone.display();
        }
    }

    boolean isNotFinished(int[][] robotPosition) {
        for (int k = 0; k < this.zones.length; k++) {
            if (this.zones[k].isNotFinished(robotPosition[k])) {
                return true;
            }
        }
        return false;
    }
}
