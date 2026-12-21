package fr.tbarthelemy.aoc.y2026.day6;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

import java.util.List;
import java.util.Map;

public class Day6 {

    static void main() {
        String[] instructions = ReadInput.read(6);
        System.out.println(solvePart1(instructions));
        System.out.println(solvePart2(instructions, new int[]{47, 30}, new int[]{29, 59}, new int[]{56, 35}, "2026"));
    }

    static int solvePart1(String[] instructions) {
        return Integer.parseInt(findMiddle(fillAirfield(instructions)));
    }

    static String solvePart2(String[] instructions, int[] coordReal1, int[] coordReal2, int[] coordReal3, String lightToFind) {
        String[][] array = fillAirfield(instructions).toMatrix();
        int[] coordTheo1 = findCoord(array, "1");
        int[] coordTheo2 = findCoord(array, "2");
        int[] coordTheo3 = findCoord(array, "3");
        int[] coordTheon = findCoord(array, lightToFind);

        int[] coordRealn = findRealCoord(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3, coordTheon);
        return coordRealn[0] + "," + coordRealn[1];
    }

    static int[] findRealCoord(int[] coordReal1, int[] coordReal2, int[] coordReal3, int[] coordTheo1, int[] coordTheo2, int[] coordTheo3, int[] coordTheon) {
        if (checkConfig(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3)) {
            return new int[] {coordTheon[0] - coordTheo1[0] + coordReal1[0], coordTheon[1] - coordTheo1[1] + coordReal1[1]};
        }
        coordTheo1 = oppose(coordTheo1, 0);
        coordTheo2 = oppose(coordTheo2, 0);
        coordTheo3 = oppose(coordTheo3, 0);
        coordTheon = oppose(coordTheon, 0);
        if (checkConfig(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3)) {
            return new int[] {coordTheon[0] - coordTheo1[0] + coordReal1[0], coordTheon[1] - coordTheo1[1] + coordReal1[1]};
        }
        coordTheo1 = oppose(coordTheo1, 1);
        coordTheo2 = oppose(coordTheo2, 1);
        coordTheo3 = oppose(coordTheo3, 1);
        coordTheon = oppose(coordTheon, 1);
        if (checkConfig(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3)) {
            return new int[] {coordTheon[0] - coordTheo1[0] + coordReal1[0], coordTheon[1] - coordTheo1[1] + coordReal1[1]};
        }
        coordTheo1 = oppose(coordTheo1, 0);
        coordTheo2 = oppose(coordTheo2, 0);
        coordTheo3 = oppose(coordTheo3, 0);
        coordTheon = oppose(coordTheon, 0);
        if (checkConfig(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3)) {
            return new int[] {coordTheon[0] - coordTheo1[0] + coordReal1[0], coordTheon[1] - coordTheo1[1] + coordReal1[1]};
        }

        coordTheo1 = echange(coordTheo1);
        coordTheo2 = echange(coordTheo2);
        coordTheo3 = echange(coordTheo3);
        coordTheon = echange(coordTheon);
        if (checkConfig(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3)) {
            return new int[] {coordTheon[0] - coordTheo1[0] + coordReal1[0], coordTheon[1] - coordTheo1[1] + coordReal1[1]};
        }
        coordTheo1 = oppose(coordTheo1, 0);
        coordTheo2 = oppose(coordTheo2, 0);
        coordTheo3 = oppose(coordTheo3, 0);
        coordTheon = oppose(coordTheon, 0);
        if (checkConfig(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3)) {
            return new int[] {coordTheon[0] - coordTheo1[0] + coordReal1[0], coordTheon[1] - coordTheo1[1] + coordReal1[1]};
        }
        coordTheo1 = oppose(coordTheo1, 1);
        coordTheo2 = oppose(coordTheo2, 1);
        coordTheo3 = oppose(coordTheo3, 1);
        coordTheon = oppose(coordTheon, 1);
        if (checkConfig(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3)) {
            return new int[] {coordTheon[0] - coordTheo1[0] + coordReal1[0], coordTheon[1] - coordTheo1[1] + coordReal1[1]};
        }
        coordTheo1 = oppose(coordTheo1, 0);
        coordTheo2 = oppose(coordTheo2, 0);
        coordTheo3 = oppose(coordTheo3, 0);
        coordTheon = oppose(coordTheon, 0);
        if (checkConfig(coordReal1, coordReal2, coordReal3, coordTheo1, coordTheo2, coordTheo3)) {
            return new int[] {coordTheon[0] - coordTheo1[0] + coordReal1[0], coordTheon[1] - coordTheo1[1] + coordReal1[1]};
        }
        return new int[2];
    }

    static int[] oppose(int[] tableau) {
        return new int[] {-tableau[0], -tableau[1]};
    }

    static int[] oppose(int[] tableau, int position) {
        if (position == 0) {
            return new int[] {-tableau[0], tableau[1]};
        }
        if (position == 1) {
            return new int[] {tableau[0], -tableau[1]};
        }
        return tableau;
    }

    static int[] echange(int[] tableau) {
        return new int[] {tableau[1], tableau[0]};
    }

    static boolean checkConfig(int[] coordReal1, int[] coordReal2, int[] coordReal3, int[] coordTheo1, int[] coordTheo2, int[] coordTheo3) {
        return (coordReal1[0] - coordReal2[0] == coordTheo1[0] - coordTheo2[0])
                && (coordReal1[1] - coordReal2[1] == coordTheo1[1] - coordTheo2[1])
                && (coordReal1[0] - coordReal3[0] == coordTheo1[0] - coordTheo3[0])
                && (coordReal1[1] - coordReal3[1] == coordTheo1[1] - coordTheo3[1])
                && (coordReal3[0] - coordReal2[0] == coordTheo3[0] - coordTheo2[0])
                && (coordReal3[1] - coordReal2[1] == coordTheo3[1] - coordTheo2[1]);
    }

    static int[] findCoord(String[][] airfieldMatrix, String light) {
        for (int row = 0; row < airfieldMatrix.length; row ++) {
            for (int col = 0; col < airfieldMatrix.length; col ++) {
                if (airfieldMatrix[col][row].equals(light)) {
                    return new int[]{row, col};
                }
            }
        }
        return new int[2];
    }

    static LightingSystem fillAirfield(String[] instructions) {
        String[] sep1;
        String light1;
        String[] lights;
        LightingSystem airfield = new LightingSystem();
        for (String instruction: instructions) {
            sep1 = instruction.split("-");
            light1 = sep1[0];
            lights = sep1[1].split(",");
            for (String light: lights) {
                airfield.addLight(light1);
                airfield.addLight(light);
                airfield.addEdge(light1, light);
            }
        }
        return airfield;
    }

    static String findMiddle(LightingSystem airfield) {
        String [] contour;
        int k;
        while (airfield.countLights() > 1) {
            contour = new String[4 * (airfield.countLights() - 1)];
            k = 0;
            for (Map.Entry<String, List<String>> light : airfield.system.entrySet()) {
                if (airfield.countEdge(light.getKey()) < 4) {
                    contour[k] = light.getKey();
                    k++;
                }
            }
            for (int j = 0; j < contour.length; j++) {
                airfield.removeLight(contour[j]);
            }
        }
        return airfield.getFirstLight();
    }

}
