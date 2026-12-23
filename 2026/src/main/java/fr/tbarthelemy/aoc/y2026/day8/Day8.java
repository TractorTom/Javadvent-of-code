package fr.tbarthelemy.aoc.y2026.day8;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

public class Day8 {

    static void main() {
        String[] parameters = ReadInput.read(8);
        System.out.println(solvePart1(parameters));
        System.out.println(solvePart2(parameters));
    }

    static String solvePart1(String[] parameters) {
        String seed = parameters[0].split(" ")[1];
        int start = Integer.parseInt(parameters[1].split(" ")[2]);
        int length = Integer.parseInt(parameters[2].split(" ")[2]);
        return findPassword(seed, start, length);
    }

    static String solvePart2(String[] parameters) {
        String seed = parameters[0].split(" ")[1];
        int start = Integer.parseInt(parameters[1].split(" ")[2]);
        int length = Integer.parseInt(parameters[2].split(" ")[2]);
        return findPassword(seed, start + 100000000000000L, length);
    }

    static String findPassword(String seed, long start, int length) {
        char[] passwordChar = new char[length];
        for (long position = start; position < start + length; position++) {
            passwordChar[(int) (position - start)] = findNthLetter(seed, position - 1);
        }
        return new String(passwordChar);
    }

    static int minimumStep(long position, int longueurInitiale) {
        return (int) Math.ceil((Math.sqrt((double) 1 + 8 * (position - longueurInitiale)) - 1) / 2);
    }

    static long lengthAfterStepN(int step, int longueurInitiale) {
        return longueurInitiale + (step * ((long) step + 1)) / 2;
    }

    static char findNthLetter(String seed, long position) {
        int lengthSeed = seed.length();
        if (position < lengthSeed) {
            return seed.toCharArray()[(int) position];
        }
        int step = minimumStep(position + 1, lengthSeed);
        long newPosition = step - 1 + lengthAfterStepN(step, lengthSeed) - position - 1;
        return findNthLetter(seed, newPosition);
    }
}
