package fr.tbarthelemy.aoc.y2026.day10;

import fr.tbarthelemy.aoc.common.map.GraphMap;
import fr.tbarthelemy.aoc.common.matrix.Matrix;

public class Zone {
    GraphMap map;
    int[] shelter;

    Zone(Matrix matrix) {
        this.map = new GraphMap(matrix);
        this.shelter = new int[] {matrix.nrow() - 2, matrix.ncol() - 2};
    }

    Zone(Zone zone) {
        this.map = new GraphMap(zone.map);
        this.shelter = new int[] {zone.nrow() - 2, zone.ncol() - 2};
    }

    boolean isNotFinished(int[] robotPosition) {
        return this.map.getValue(robotPosition) != 'S';
    }

    private int ncol() {
        return this.map.ncol();
    }

    private int nrow() {
        return this.map.nrow();
    }

    void display() {
        this.map.display();
    }
}
