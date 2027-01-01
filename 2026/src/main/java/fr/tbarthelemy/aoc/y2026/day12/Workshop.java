package fr.tbarthelemy.aoc.y2026.day12;

import fr.tbarthelemy.aoc.common.direction.Direction;

import java.util.*;

import static fr.tbarthelemy.aoc.common.direction.Direction.*;

public class Workshop {
    final Room[] rooms;
    final int size;
    Map<Character, Map<Direction, Map<Direction, Long>>>[] distance;
    final int[] up;
    final int[] down;
    final int[] left;
    final int[] right;

    public Workshop(Room[] rooms) {
        this.rooms = rooms;
        this.distance = new HashMap[10];
        this.size = rooms[0].size;
        this.up = rooms[0].up;
        this.down = rooms[0].down;
        this.right = rooms[0].right;
        this.left = rooms[0].left;
    }

    public Workshop(String[] schematic) {
        this.size = schematic[2].length();
        int pas = 2 * this.size + 5;
        int nbRooms = (schematic.length + 2) / pas;

        this.rooms = new Room[nbRooms];
        String[] recursiveMode;
        String[] mundaneMode;
        char type;

        for (int idRoom = 0; idRoom < nbRooms; idRoom++) {
            type = schematic[idRoom * pas].charAt(6);
            recursiveMode = new String[this.size];
            mundaneMode = new String[this.size];
            for (int k = 0; k < this.size; k++) {
                recursiveMode[k] = schematic[idRoom * pas + 2 + k];
                mundaneMode[k] = schematic[idRoom * pas + 3 + this.size + k];
            }
            this.rooms[idRoom] = new Room(type, recursiveMode, mundaneMode);
        }

        this.distance = new HashMap[10];
        this.up = rooms[0].up;
        this.down = rooms[0].down;
        this.right = rooms[0].right;
        this.left = rooms[0].left;
    }

    EnumMap<Direction, Boolean>[][] initBooleanEnum() {
        EnumMap<Direction, Boolean>[][] booleanEnum = new EnumMap[this.size][this.size];
        EnumMap<Direction, Boolean> oneEnumMap;

        for (int k = 0; k < this.size; k++) {
            for (int j = 0; j < this.size; j++) {
                oneEnumMap = new EnumMap<Direction, Boolean>(Direction.class);
                oneEnumMap.put(UP, false);
                oneEnumMap.put(LEFT, false);
                oneEnumMap.put(RIGHT, false);
                oneEnumMap.put(DOWN, false);
                booleanEnum[k][j] = oneEnumMap;
            }
        }

        return booleanEnum;
    }
    EnumMap<Direction, Long>[][] initLongEnum() {
        EnumMap<Direction, Long>[][] longEnum = new EnumMap[this.size][this.size];
        EnumMap<Direction, Long> oneEnumMap;

        for (int k = 0; k < this.size; k++) {
            for (int j = 0; j < this.size; j++) {
                oneEnumMap = new EnumMap<Direction, Long>(Direction.class);
                oneEnumMap.put(UP, -1L);
                oneEnumMap.put(LEFT, -1L);
                oneEnumMap.put(RIGHT, -1L);
                oneEnumMap.put(DOWN, -1L);
                longEnum[k][j] = oneEnumMap;
            }
        }

        return longEnum;
    }

    Direction getNewDirectionChangingSquare(Direction nextDirection) {
        if (nextDirection == UP) {
            nextDirection = DOWN;
        } else if (nextDirection == DOWN) {
            nextDirection = UP;
        } else if (nextDirection == LEFT) {
            nextDirection = RIGHT;
        } else if (nextDirection == RIGHT) {
            nextDirection = LEFT;
        }

        return nextDirection;
    }

    boolean isFinished(List<int[]> openPositions, int[] currentPosition, int[] stopPosition, Direction currentDirection, Direction stopDirection) {
        return !openPositions.isEmpty() && !(Arrays.equals(currentPosition, stopPosition) && currentDirection == stopDirection);
    }

    long computeDistance(int rec, Room room, Direction startDirection, Direction stopDirection){
        EnumMap<Direction, Boolean>[][] hasBeenVisited = initBooleanEnum();
        EnumMap<Direction, Long>[][] distanceMatrix = initLongEnum();
        EnumMap<Direction, Boolean>[][] isInOpenList = initBooleanEnum();

        int[] currentPosition;
        Direction currentDirection;
        long currentDistance;

        List<int[]> openPositions = new ArrayList<>();
        List<Direction> openDirections = new ArrayList<>();

        openPositions.add(room.getPosition(startDirection));
        openDirections.add(startDirection);

        int idPosition = 0;

        currentPosition = openPositions.get(idPosition);
        currentDirection = openDirections.get(idPosition);
        isInOpenList[currentPosition[0]][currentPosition[1]].put(currentDirection, true);
        distanceMatrix[currentPosition[0]][currentPosition[1]].put(currentDirection, 0L);

        int[] stopPosition = room.getPosition(stopDirection);

        int[] nextPosition;
        long addedDistance;
        long nextDistance;

        while (!isFinished(openPositions, currentPosition, stopPosition, currentDirection, stopDirection)) {
            idPosition = getMinIndex(openPositions, openDirections, distanceMatrix);

            currentPosition = openPositions.get(idPosition);
            currentDirection = openDirections.get(idPosition);
            currentDistance = distanceMatrix[currentPosition[0]][currentPosition[1]].get(currentDirection);
            hasBeenVisited[currentPosition[0]][currentPosition[1]].put(currentDirection, true);

            for (Direction nextDirection : Direction.values()) {
                if (canGoThere(rec, room, currentPosition, currentDirection, nextDirection, hasBeenVisited)) {

                    if (currentDirection != nextDirection) {
                        addedDistance = distance[rec - 1].get(room.recursiveMode.getValue(currentPosition)).get(currentDirection).get(nextDirection);
                        nextPosition = currentPosition;
                        nextDistance = currentDistance + addedDistance;
                    } else {
                        nextPosition = nextDirection.move(currentPosition);
                        nextDistance = currentDistance + 1L;
                        nextDirection = getNewDirectionChangingSquare(nextDirection);
                    }

                    if (Boolean.TRUE.equals(isInOpenList[nextPosition[0]][nextPosition[1]].get(nextDirection))) {
                        nextDistance = Math.min(nextDistance, distanceMatrix[nextPosition[0]][nextPosition[1]].get(nextDirection));
                    } else {
                        openPositions.add(nextPosition);
                        openDirections.add(nextDirection);
                        isInOpenList[nextPosition[0]][nextPosition[1]].put(nextDirection, true);
                    }
                    distanceMatrix[nextPosition[0]][nextPosition[1]].put(nextDirection, nextDistance);
                }
            }

            openPositions.remove(idPosition);
            openDirections.remove(idPosition);
        }

        return  distanceMatrix[stopPosition[0]][stopPosition[1]].get(stopDirection);
    }

    boolean canGoThere(int rec, Room room, int[] currentPosition, Direction currentDirection, Direction nextDirection, EnumMap<Direction, Boolean>[][] hasBeenVisited) {
        int[] nextPosition = nextDirection.move(currentPosition);


        if (currentDirection != nextDirection) {
            if (this.distance[rec - 1].get(room.recursiveMode.getValue(currentPosition)).get(currentDirection).get(nextDirection) == -1L
                    || Boolean.TRUE.equals(hasBeenVisited[currentPosition[0]][currentPosition[1]].get(nextDirection))) {
                return false;
            }
        } else if (nextPosition[0] < 0 || nextPosition[0] >= this.size || nextPosition[1] < 0 || nextPosition[1] >= this.size
                || Boolean.TRUE.equals(hasBeenVisited[nextPosition[0]][nextPosition[1]].get(nextDirection))) {
            return false;
        }
        return true;
    }


    int getMinIndex(List<int[]> openPositions, List<Direction> openDirections, EnumMap<Direction, Long>[][] distanceMatrix) {
        int index = 0;
        long lowestScore = Long.MAX_VALUE;

        int[] position;
        Direction direction;

        for (int k = 0; k < openPositions.size(); k++) {
            position = openPositions.get(k);
            direction = openDirections.get(k);
            if (distanceMatrix[position[0]][position[1]].get(direction) < lowestScore) {
                index = k;
                lowestScore = distanceMatrix[position[0]][position[1]].get(direction);
            }
        }
        return index;
    }

    void fillDistanceOneRecursion(int rec) {
        Map<Direction, Map<Direction, Long>> distanceOneRoom;
        Map<Direction, Long> distanceOneDir;

        for (Room room: this.rooms) {
            distanceOneRoom = new EnumMap<>(Direction.class);
            for (Direction dir1: Direction.values()) {
                distanceOneDir = new EnumMap<>(Direction.class);
                for (Direction dir2: Direction.values()) {
                    if (dir1 == dir2) {
                        distanceOneDir.put(dir2, -1L);
                    } else {
                        distanceOneDir.put(dir2, computeDistance(rec, room, dir1, dir2));
                    }
                }
                distanceOneRoom.put(dir1, distanceOneDir);
            }
            this.distance[rec].put(room.type, distanceOneRoom);
        }
    }

    void fillDistanceMatrix() {
        this.distance[0] = new HashMap<>();
        for (Room room : this.rooms) {
            this.distance[0].put(room.type, room.solveMundane());
        }

        for (int rec = 1; rec < 10; rec ++) {
            this.distance[rec] = new HashMap<>();
            fillDistanceOneRecursion(rec);
        }
    }

    void display() {
        System.out.println("Workshop :");
        for (Room room : this.rooms) {
            room.display();
        }

        System.out.println("Distance à 0 :");
        for (Room room : this.rooms) {
            System.out.println("Room: " + room.type);
            for (Direction dir1 : Direction.values()) {
                for (Direction dir2 : Direction.values()) {
                    System.out.println("De " + dir1 + " à " + dir2 + " : " + distance[0].get(room.type).get(dir1).get(dir2) + " steps.");
                }
            }
        }

        System.out.println("Distance à 1 :");
        for (Room room : this.rooms) {
            System.out.println("Room: " + room.type);
            for (Direction dir1 : Direction.values()) {
                for (Direction dir2 : Direction.values()) {
                    System.out.println("De " + dir1 + " à " + dir2 + " : " + distance[1].get(room.type).get(dir1).get(dir2) + " steps.");
                }
            }
        }
    }
}
