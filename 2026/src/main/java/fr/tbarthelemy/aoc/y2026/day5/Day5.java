package fr.tbarthelemy.aoc.y2026.day5;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

import java.util.HashSet;
import java.util.Set;

public class Day5 {

    static void main() {
        String[] buttons = ReadInput.read(5);
        System.out.println(solvePart1(buttons));
        System.out.println(solvePart2(buttons));
    }

    static int solvePart1(String[] buttons) {
        buttons = buttons[0].split(" ");
        return sumSet(listCookingTimes(formatButtons(buttons)));
    }

    static int solvePart2(String[] buttons) {
        buttons = buttons[0].split(" ");
        return sumSet(listAllCookingTimes(formatButtons(buttons)));
    }

    static Buttons formatButtons(String[] stringButtons) {
        Button[] microwave = new Button[stringButtons.length];
        for (int k = 0; k < stringButtons.length; k++) {
            microwave[k] = formatButtons(stringButtons[k]);
        }
        return new Buttons(microwave);
    }

    static Button formatButtons(String stringButton) {
        Button button;
        char[] decorticatedButton = stringButton.toCharArray();
        if (stringButton.length() == 3) {
            button = new Button(decorticatedButton[1] - '0', "add");
        } else if (stringButton.length() == 5) {
            button = new Button("oct");
        } else if (decorticatedButton[1] == '*') {
            button = new Button(decorticatedButton[2] - '0', "mult");
        } else if (decorticatedButton[1] == '/') {
            button = new Button(decorticatedButton[2] - '0', "div");
        } else if (decorticatedButton[1] == 'b') {
            button = new Button("rem");
        } else if (decorticatedButton[2] == '-') {
            button = new Button(decorticatedButton[1] - '0', decorticatedButton[4] - '0',"rep");
        } else {
            throw new RuntimeException("Erreur");
        }
        return button;
    }

    static int appends(int screenValue, int a) {
        return screenValue * 10 + a;
    }

    static int multiplies(int screenValue, int a) {
        return screenValue * a;
    }

    static int divides(int screenValue, int a) {
        return screenValue / a;
    }

    static int replaces(int screenValue, int a, int b) {
        if (a == screenValue) {
            return b;
        }
        int nbDigits = (int) Math.log10(screenValue) + 1;
        int digits;
        for (int k = 0; k < nbDigits; k++) {
            digits = (screenValue / Math.powExact(10, k)) % 10;
            if (digits == a) {
                screenValue += (b - digits) * Math.powExact(10, k);
            }
        }
        return screenValue;
    }

    static int oct(int screenValue) {
        return Integer.parseInt(Integer.toString(screenValue, 8));
    }

    static int removes(int screenValue) {
        return screenValue / 10;
    }

    static Set<Integer> listCookingTimes(Buttons buttons) {
        Set<Integer> newCookingTimes;
        Set<Integer> cookingTimes = new HashSet<>();
        cookingTimes.add(0);
        for (int n = 0; n < 3; n++) {
            newCookingTimes = new HashSet<>();
            for (Button button: buttons.microwave) {
                for (int screenValue: cookingTimes) {
                    newCookingTimes.add(appliesPresses(screenValue, button));
                }
            }
            for (int newScreenValue: newCookingTimes) {
                cookingTimes.add(newScreenValue);
            }
        }
        return cookingTimes;
    }

    static Set<Integer> listAllCookingTimes(Buttons buttons) {
        Set<Integer> newCookingTimes;
        Set<Integer> cookingTimes = new HashSet<>();
        cookingTimes.add(0);
        boolean moreTimes = true;
        int aScreenValue;
        while (moreTimes) {
            moreTimes = false;
            newCookingTimes = new HashSet<>();
            for (Button button: buttons.microwave) {
                for (int screenValue: cookingTimes) {
                    aScreenValue = appliesPresses(screenValue, button);
                    if (!cookingTimes.contains(aScreenValue) && aScreenValue < 10000) {
                        moreTimes = true;
                        newCookingTimes.add(aScreenValue);
                    }
                }
            }
            for (int newScreenValue: newCookingTimes) {
                cookingTimes.add(newScreenValue);
            }
        }
        return cookingTimes;
    }

    static int sumSet (Set<Integer> cookingTimes) {
        int sum = 0;
        for (int screenValue: cookingTimes) {
            sum += screenValue;
        }
        return sum;
    }

    static int appliesPresses(int screenValue, Button button) {
        int newScreenValue;
        if (button.type == "add") {
            newScreenValue = appends(screenValue, button.a);
        } else if (button.type == "mult") {
            newScreenValue = multiplies(screenValue, button.a);
        } else if (button.type == "div") {
            newScreenValue = divides(screenValue, button.a);
        } else if (button.type == "rep") {
            newScreenValue = replaces(screenValue, button.a, button.b);
        } else if (button.type == "oct") {
            newScreenValue = oct(screenValue);
        } else if (button.type == "rem") {
            newScreenValue = removes(screenValue);
        } else {
            throw new RuntimeException("Erreur");
        }
        return newScreenValue;
    }

}
