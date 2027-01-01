package fr.tbarthelemy.aoc.common.translating;

public class Translating {

    public static Character[] fromCharArrayToCharacterArray(char[] array) {
        Character[] newArray = new Character[array.length];
        for (int k = 0; k < array.length; k++) {
            newArray[k] = array[k];
        }
        return newArray;
    }

    public static char[][] fromStringArrayToCharMatrix(String[] array) {
        int nrow = array.length;
        int ncol = array[0].length();
        char[][] matrix = new char[nrow][ncol];
        for (int k = 0;k < nrow;k++) {
            matrix[k] = array[k].toCharArray();
        }
        return(matrix);
    }

    public static Character[][] fromStringArrayToCharacterMatrix(String[] array) {
        int nrow = array.length;
        Character[][] matrix = new Character[nrow][];
        for (int k = 0;k < nrow;k++) {
            matrix[k] = fromCharArrayToCharacterArray(array[k].toCharArray());
        }
        return(matrix);
    }

    public static char[] mergeString(String[] tableauString) {
        int totalLength = 0;
        for (String oneString: tableauString) {
            totalLength += oneString.length();
        }
        char[] tableauChar = new char[totalLength];
        char[] tableauOneString;
        int index = 0;
        for (String oneString: tableauString) {
           tableauOneString = oneString.toCharArray();
            for (int k = 0; k < oneString.length(); k++) {
                tableauChar[index + k] = tableauOneString[k];
            }
            index += oneString.length();
        }
        return tableauChar;
    }
}
