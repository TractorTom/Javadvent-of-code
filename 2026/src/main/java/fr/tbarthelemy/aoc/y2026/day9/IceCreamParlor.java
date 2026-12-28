package fr.tbarthelemy.aoc.y2026.day9;

import fr.tbarthelemy.aoc.common.matrix.Matrix;
import fr.tbarthelemy.aoc.common.matrix.Position;

import java.util.*;

import static fr.tbarthelemy.aoc.common.array.Array.contains;

public class IceCreamParlor {
    Matrix mainboard;

    static final char[] availableTiles = {'F', 'L', 'J', '7', '|', '-'};
    static Map<Character, Boolean> candidatesList = new HashMap<>();

    IceCreamParlor(char [][] mainboard) {
        this.mainboard = new Matrix(mainboard);
    }
    IceCreamParlor(Matrix mainboard) {
        this.mainboard = new Matrix(mainboard);
    }

    IceCreamParlor(IceCreamParlor parlor) {
        this.mainboard = new Matrix(parlor.mainboard);
    }

    int nrow() {
        return this.mainboard.nrow();
    }

    int ncol() {
        return this.mainboard.ncol();
    }
    void completeSingleShape(boolean withPath) {
        boolean isModified = this.completeOneRoundSingleShape(withPath);
        while (isModified) {
            isModified = this.completeOneRoundSingleShape(withPath);
        }
        if (withPath) {
            this.completeSingleShape(false);
        }
    }

    boolean completeOneRoundSingleShape(boolean withPath) {
        boolean isModified = false;
        int nrow = this.nrow();
        int ncol = this.ncol();
        for (int row = 1;row < nrow - 1;row++) {
            for (int col = 1; col < ncol - 1; col ++) {
                isModified = isModified || completeOnePositionSingleShape(new int[]{row, col}, withPath);
            }
        }
        return isModified;
    }

    boolean completeOnePositionSingleShape(int[] position, boolean withPath) {
        char currentTile = this.getTile(position);
        if (currentTile == '.') {
            char candidate = findCandidate(position, withPath);
            if (candidate != 'A') {
                this.putTile(candidate, position);
                return true;
            }
        }
        return false;
    }

    int[] followPath(int[] fromPosition, int[] currentPosition) {
        int[] positionA;
        int[] positionB;
        int[] positionC;

        positionC = this.getNextPosition(fromPosition, currentPosition);
        positionA = currentPosition;
        positionB = positionC;

        while (this.getTile(positionB) != '.') {
            positionC = this.getNextPosition(positionA, positionB);
            positionA = positionB;
            positionB = positionC;
        }

        return positionB;
    }

    void fillCandidatesList(int[] position) {
        fillCandidatesList(this.getTile(new int[]{position[0] - 1, position[1]}), this.getTile(new int[]{position[0] + 1, position[1]}), this.getTile(new int[]{position[0], position[1] - 1}), this.getTile(new int[]{position[0], position[1] + 1}));
    }

    static void fillCandidatesList(char up, char down, char left, char right) {
        if (contains(new char[]{'L', 'J', '-', '#'}, up)) {
            candidatesList.put('L', false);
            candidatesList.put('|', false);
            candidatesList.put('J', false);
        } else if (contains(new char[]{'|', '7', 'F'}, up)) {
            candidatesList.put('7', false);
            candidatesList.put('-', false);
            candidatesList.put('F', false);
        }

        if (contains(new char[]{'7', 'F', '-', '#'}, down)) {
            candidatesList.put('7', false);
            candidatesList.put('|', false);
            candidatesList.put('F', false);
        } else if (contains(new char[]{'L', '|', 'J'}, down)) {
            candidatesList.put('L', false);
            candidatesList.put('-', false);
            candidatesList.put('J', false);
        }

        if (contains(new char[]{'7', '|', 'J', '#'}, left)) {
            candidatesList.put('7', false);
            candidatesList.put('-', false);
            candidatesList.put('J', false);
        } else if (contains(new char[]{'L', '-', 'F'}, left)) {
            candidatesList.put('L', false);
            candidatesList.put('|', false);
            candidatesList.put('F', false);
        }

        if (contains(new char[]{'L', '|', 'F', '#'}, right)) {
            candidatesList.put('L', false);
            candidatesList.put('-', false);
            candidatesList.put('F', false);
        } else if (contains(new char[]{'J', '-', '7'}, right)) {
            candidatesList.put('J', false);
            candidatesList.put('|', false);
            candidatesList.put('7', false);
        }
    }

    static char findCandidate(char up, char down, char left, char right) {
        List<Character> candidates = getCandidates(up, down, left, right);
        if (candidates.size() == 1) {
            return candidates.getFirst();
        }
        return 'A';
    }

    char findCandidate(int[] position) {
        char up = this.getTile(new int[] {position[0] - 1, position[1]});
        char down = this.getTile(new int[] {position[0] + 1, position[1]});
        char left = this.getTile(new int[] {position[0], position[1] - 1});
        char right = this.getTile(new int[] {position[0], position[1] + 1});
        return findCandidate(up, down, left, right);
    }

    char findCandidate(int[] position, boolean withPath) {
        int[] upPosition = {position[0] - 1, position[1]};
        int[] downPosition = {position[0] + 1, position[1]};
        int[] leftPosition = {position[0], position[1] - 1};
        int[] rightPosition = {position[0], position[1] + 1};
        char up = this.getTile(upPosition);
        char down = this.getTile(downPosition);
        char left = this.getTile(leftPosition);
        char right = this.getTile(rightPosition);
        if (withPath) {
            int[] endOfPath = new int[2];

            if (up == '|' || up == '7' || up == 'F') {
                endOfPath = followPath(position, upPosition);
            } else if (down == 'L' || down == '|' || down == 'J') {
                endOfPath = followPath(position, downPosition);
            } else if (left == 'L' || left == '-' || left == 'F') {
                endOfPath = followPath(position, leftPosition);
            } else if (right == 'J' || right == '-' || right == '7') {
                endOfPath = followPath(position, rightPosition);
            }

            if (Arrays.equals(endOfPath, upPosition)) {
                up = '#';
            } else if (Arrays.equals(endOfPath, downPosition)) {
                down = '#';
            } else if (Arrays.equals(endOfPath, leftPosition)) {
                left = '#';
            } else if (Arrays.equals(endOfPath, rightPosition)) {
                right = '#';
            }
        }
        return findCandidate(up, down, left, right);
    }

    static long computeFactor(int row, int col) {
        return row + (col - 1) * 1000L;
    }

    static long computeBasePrintingTime(char tile) {
        if (tile == '|') {
            return 2L;
        }
        if (tile == '-') {
            return 3L;
        }
        if (tile == 'F') {
            return 5L;
        }
        if (tile == '7') {
            return 7L;
        }
        if (tile == 'L') {
            return 11L;
        }
        if (tile == 'J') {
            return 13L;
        }
        return 0L;
    }

    long countTime() {
        long printingTime = 0L;
        int nrow = this.nrow();
        int ncol = this.ncol();
        for (int row = 1;row < nrow - 1;row++) {
            for (int col = 1; col < ncol - 1; col ++) {
                printingTime += computeBasePrintingTime(this.getTile(row, col)) * computeFactor(row, col);
            }
        }
        return printingTime;
    }

    static void initCandidatesList() {
        for (char tile: availableTiles) {
            candidatesList.put(tile, true);
        }
    }

    List<Character> getCandidates(int[] position) {
        return getCandidates(this.getTile(new int[] {position[0] - 1, position[1]}), this.getTile(new int[] {position[0] + 1, position[1]}), this.getTile(new int[] {position[0], position[1] - 1}), this.getTile(new int[] {position[0], position[1] + 1}));
    }

    static List<Character> getCandidates(char up, char down, char left, char right) {
        initCandidatesList();
        fillCandidatesList(up, down, left, right);

        List<Character> candidates = new ArrayList<>();
        for (Map.Entry<Character, Boolean> tile : candidatesList.entrySet()) {
            if (Boolean.TRUE.equals(tile.getValue())) {
                candidates.add(tile.getKey());
            }
        }
        return candidates;
    }

    int[] getNextPositionAfterJ(int[] fromPosition, int[] currentPosition) {
        if (fromPosition[0] == currentPosition[0]) {
            return new int[] {currentPosition[0] - 1, currentPosition[1]};
        } else {
            return new int[] {currentPosition[0], currentPosition[1] - 1};
        }
    }
    int[] getNextPositionAfterL(int[] fromPosition, int[] currentPosition) {
        if (fromPosition[0] == currentPosition[0]) {
            return new int[] {currentPosition[0] - 1, currentPosition[1]};
        } else {
            return new int[] {currentPosition[0], currentPosition[1] + 1};
        }
    }
    int[] getNextPositionAfterF(int[] fromPosition, int[] currentPosition) {
        if (fromPosition[0] == currentPosition[0]) {
            return new int[] {currentPosition[0] + 1, currentPosition[1]};
        } else {
            return new int[] {currentPosition[0], currentPosition[1] + 1};
        }
    }
    int[] getNextPositionAfter7(int[] fromPosition, int[] currentPosition) {
        if (fromPosition[0] == currentPosition[0]) {
            return new int[] {currentPosition[0] + 1, currentPosition[1]};
        } else {
            return new int[] {currentPosition[0], currentPosition[1] - 1};
        }
    }
    int[] getNextPositionAfterHorizontal(int[] fromPosition, int[] currentPosition) {
        if (fromPosition[1] == currentPosition[1] - 1) {
            return new int[] {currentPosition[0], currentPosition[1] + 1};
        } else {
            return new int[] {currentPosition[0], currentPosition[1] - 1};
        }
    }
    int[] getNextPositionAfterVertical(int[] fromPosition, int[] currentPosition) {
        if (fromPosition[0] == currentPosition[0] - 1) {
            return new int[] {currentPosition[0] + 1, currentPosition[1]};
        } else {
            return new int[] {currentPosition[0] - 1, currentPosition[1]};
        }
    }

    int[] getNextPosition(int[] fromPosition, int[] currentPosition) {
        char currentTile = this.getTile(currentPosition);
        if (currentTile == '.' || currentTile == '#') {
            throw new RuntimeException("La current Tile est vide ou un obstacle.");
        }

        if (currentTile == 'J') {
            return getNextPositionAfterJ(fromPosition, currentPosition);
        } else if (currentTile == 'L') {
            return getNextPositionAfterL(fromPosition, currentPosition);
        } else if (currentTile == 'F') {
            return getNextPositionAfterF(fromPosition, currentPosition);
        } else if (currentTile == '7') {
            return getNextPositionAfter7(fromPosition, currentPosition);
        } else if (currentTile == '-') {
            return getNextPositionAfterHorizontal(fromPosition, currentPosition);
        } else if (currentTile == '|') {
            return getNextPositionAfterVertical(fromPosition, currentPosition);
        }

        return fromPosition;
    }

    boolean isFinished() {
        return !this.mainboard.contains('.');
    }

    void putTile(char tile, Position position) {
        this.mainboard.putValue(tile, position);
    }

    void putTile(char tile, int[] position) {
        this.mainboard.putValue(tile, position[0], position[1]);
    }

    char getTile(Position position) {
        return this.mainboard.getValue(position);
    }

    char getTile(int row, int col) {
        return this.mainboard.getValue(row, col);
    }

    char getTile(int[] position) {
        return this.mainboard.getValue(position[0], position[1]);
    }
}
