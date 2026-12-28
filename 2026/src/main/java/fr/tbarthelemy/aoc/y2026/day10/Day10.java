package fr.tbarthelemy.aoc.y2026.day10;

import fr.tbarthelemy.aoc.common.matrix.Matrix;
import fr.tbarthelemy.aoc.common.reading.ReadInput;

import java.util.ArrayList;
import java.util.List;

import static fr.tbarthelemy.aoc.common.array.Array.*;
import static fr.tbarthelemy.aoc.common.array.Array.findValue;

public class Day10 {

    static void main() {
        String[] map = ReadInput.read(10);
        System.out.println(solvePart1(map));
        System.out.println(solvePart2(map));
    }

    static void f(List<Integer> l) {
        l.add(45);
    }

    static long solvePart1(String[] map) {
        Region[] regions = formatMap(map);
        long minInstructionNb = 1;
        for (Region region : regions) {
            minInstructionNb *= region.solve();
        }
        return minInstructionNb;
    }

    static long solvePart2(String[] map) {
        Region[] regions = formatMap(map);
        long minInstructionNb = 1;
        for (Region region : regions) {
            minInstructionNb *= region.solvePart2();
        }
        return minInstructionNb;
    }

    static Region[] formatMap(String[] map) {
        Region[] regions = new Region[count(map, "") + 1];
        String[] regionString;
        int start = 0;
        int stop;
        int idRegion = 0;
        for (int k = 0; k < map.length + 1; k++) {
            if (k == map.length || map[k].isEmpty()) {
                stop = k - 1;
                regionString = new String[stop - start + 1];
                System.arraycopy(map, start, regionString, 0, stop - start + 1);
                regions[idRegion++] = formatRegion(regionString);
                start = k + 1;
            }
        }
        return regions;
    }

    static Region formatRegion(String[] regionString) {
        int[] indexLimits = findLimits(regionString);
        Zone[] zones = new Zone[indexLimits.length - 1];
        String[] zoneString;
        int idZone = 0;
        for (int idCol = 1;idCol < indexLimits.length; idCol++) {
            zoneString = new String[regionString.length];
            for (int row = 0; row < regionString.length; row++) {
                zoneString[row] = regionString[row].substring(indexLimits[idCol - 1], indexLimits[idCol] + 1);
            }
            zones[idZone++] = new Zone(new Matrix(zoneString));
        }
        return new Region(zones);
    }

    static int[] findLimits(String[] regionString) {
        boolean[] isIndexLimits = repeat(true, regionString[0].length());
        int[] lineLimits;
        for (String line : regionString) {
            lineLimits = findValue(line.toCharArray(), '#');
            for (int k = 0; k < isIndexLimits.length; k ++) {
                isIndexLimits[k] = isIndexLimits[k] && contains(lineLimits, k);
            }
        }
        int[] indexLimits = new int[count(isIndexLimits, true)];
        int index = 0;
        for (int k = 0; k < isIndexLimits.length; k ++) {
            if (isIndexLimits[k]) {
                indexLimits[index++] = k;
            }
        }
        return indexLimits;
    }

}
