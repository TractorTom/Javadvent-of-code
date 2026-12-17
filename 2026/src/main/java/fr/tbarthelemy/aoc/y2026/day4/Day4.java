package fr.tbarthelemy.aoc.y2026.day4;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

import static fr.tbarthelemy.aoc.common.translating.Translating.mergeString;

public class Day4 {

    static void main() {
        String[] barcodes = ReadInput.read(4);
        System.out.println(solvePart1(barcodes));
        System.out.println(solvePart2(barcodes));
    }

    public static int solvePart1(String[] barcodes) {
        return sumInstructions(barcodes);
    }

    static int solvePart2(String[] barcodes) {
        return countNbInstruction(mergeString(barcodes));
    }

    static int sumInstructions(String[] barcodes) {
        int nbInstr = 0;
        for (String barcode: barcodes) {
            nbInstr += countNbInstruction(barcode.toCharArray());
        }
        return nbInstr;
    }

    static int countNbInstruction(char[] barcode) {
        for (int k = 1;k < barcode.length;k++) {
            if (checkPatternBarcode(barcode, k)) {
                return k;
            }
        }
        return barcode.length;
    }

    static boolean checkPatternBarcode(char[] barcode, int length) {
        char[] pattern = new char[length];
        for (int k = 0;k < barcode.length;k++) {
            if (pattern[k % pattern.length] == '\u0000') {
                pattern[k % pattern.length] = barcode[k];
            } else if (pattern[k % pattern.length] == '?' && barcode[k] != '?') {
                pattern[k % pattern.length] = barcode[k];
            } else if (barcode[k] != '?' && pattern[k % pattern.length] != barcode[k]) {
                return false;
            }
        }
        return true;
    }

}
