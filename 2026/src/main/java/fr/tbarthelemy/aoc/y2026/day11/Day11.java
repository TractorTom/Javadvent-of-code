package fr.tbarthelemy.aoc.y2026.day11;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day11 {

    static void main() {
        String[] software = ReadInput.read(11);
        System.out.println(solvePart1(software));
        System.out.println(solvePart2(software));
    }

    static long solvePart1(String[] software) {
        return executeSoftware(2026L, software);
    }

    static long solvePart2(String[] software) {
        return revSoftware(2026L, software);
    }

    static long executeSoftware(long input, String[] software) {
        for (String instruction : software) {
            input = executeInstruction(input, instruction);
        }
        return input;
    }

    static long executeInstruction(long input, String instruction) {
        instruction = instruction.substring(6);

        if (instruction.contains("if")) {
            long comparedValue = Long.parseLong(instruction.split(" if ")[1].split("[<>] ")[1]);
            if ((instruction.contains("<") && input >= comparedValue)
                    || (instruction.contains(">") && input <= comparedValue)) {
                return input;
            }
        }
        instruction = instruction.split(" if ")[0];
        if (instruction.contains("- acc")) {
            long addedValue = Long.parseLong(instruction.substring(0, instruction.length() - 6));
            return addedValue - input;
        } else {
            long addedValue = Long.parseLong(instruction.substring(6));
            return addedValue + input;
        }
    }

    static long revSoftware(long output, String[] software) {
        String instruction;
        List<long[]> ranges = new ArrayList<>();
        ranges.add(new long[] {output, output});
        for (int idInstruction = software.length - 1; idInstruction >= 0; idInstruction--) {
            instruction = software[idInstruction];
            updateRanges(ranges, instruction);
            removeEmptyRanges(ranges);
            sortRanges(ranges);
            mergeRanges(ranges);
        }

        long nbLocations = 0L;
        for (long[] range : ranges) {
            nbLocations += range[1] - range[0] + 1;
        }
        return nbLocations;
    }

    static void removeEmptyRanges(List<long[]> ranges) {
        for (int k = ranges.size() - 1; k >= 0; k--) {
            if (ranges.get(k)[0] > ranges.get(k)[1]) {
                ranges.remove(k);
            }
        }
    }

    static void sortRanges(List<long[]> ranges) {
        long[] range;
        for (int k = 0; k < ranges.size();k++) {
            for (int j = 0; j < ranges.size() - 1;j++) {
                if (ranges.get(j)[0] > ranges.get(j + 1)[0]) {
                    range = ranges.get(j);
                    ranges.set(j, ranges.get(j + 1));
                    ranges.set(j + 1, range);
                }
            }
        }
    }

    static void mergeRanges(List<long[]> ranges) {
        int index = 0;
        while (index < ranges.size() - 1) {
            while (index < ranges.size() - 1 && ranges.get(index + 1)[0] <= ranges.get(index)[1] + 1) {
                ranges.get(index)[1] = Math.max(ranges.get(index)[1], ranges.get(index + 1)[1]);
                ranges.remove(index + 1);
            }
            index++;
        }
    }

    static void updateRanges(List<long[]> ranges, String instruction) {
        int nbRange = ranges.size();
        long[] range;
        long[] revRange;

        long addedValue;
        boolean added;
        boolean hasCondition = instruction.contains("if");
        instruction = instruction.substring(6);
        long comparedValue = 0L;
        boolean mustBeInferior = instruction.contains("<");
        if (hasCondition) {
            comparedValue = Long.parseLong(instruction.split(" if ")[1].split("[<>] ")[1]);
            instruction = instruction.split(" if ")[0];
        }

        if (instruction.contains("- acc")) {
            addedValue = Long.parseLong(instruction.substring(0, instruction.length() - 6));
            added = false;
        } else {
            addedValue = -Long.parseLong(instruction.substring(6));
            added = true;
        }

        for (int k = 0; k < nbRange; k++) {
            range = ranges.get(k);

            if (hasCondition) {
                revRange = ranges.get(k).clone();
                executeInstructionRange(revRange, addedValue, added);
                applyConditionRange(range, !mustBeInferior, comparedValue + (mustBeInferior ? -1 : 1));
                applyConditionRange(revRange, mustBeInferior, comparedValue);
                ranges.add(revRange);
            } else {
                executeInstructionRange(range, addedValue, added);
            }
        }
    }

    static void applyConditionRange(long[] range, boolean mustBeInferior, long comparedValue) {
        if (mustBeInferior) {
            if (comparedValue <= range[0]) {
                range[0] = 1;
                range[1] = 0;
            } else if (comparedValue <= range[1]){
                range[1] = comparedValue - 1;
            }
        } else {
            if (comparedValue >= range[1]) {
                range[0] = 1;
                range[1] = 0;
            } else if (comparedValue >= range[0]){
                range[0] = comparedValue + 1;
            }
        }
    }

    static void executeInstructionRange(long[] range, long addedValue, boolean added) {
        if (added) {
            range[0] = addedValue + range[0];
            range[1] = addedValue + range[1];
        } else {
            long tmp = addedValue - range[1];
            range[1] = addedValue - range[0];
            range[0] = tmp;
        }
    }
}
