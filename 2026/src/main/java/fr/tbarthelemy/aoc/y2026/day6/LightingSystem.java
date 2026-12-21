package fr.tbarthelemy.aoc.y2026.day6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LightingSystem {
    Map<String, List<String>> system;

    LightingSystem(Map<String, List<String>> system) {
        this.system = system;
    }
    LightingSystem() {
        this.system = new HashMap<>();
    }
    void addLight(String idLight) {
        system.putIfAbsent(idLight, new ArrayList<>());
    }

    void removeLight(String idLight) {
        system.values().forEach(e -> e.remove(idLight));
        system.remove(idLight);
    }
    void removeEdge(String idLight1, String idLight2) {
        List<String> eV1 = system.get(idLight1);
        List<String> eV2 = system.get(idLight2);
        if (eV1 != null)
            eV1.remove(idLight2);
        if (eV2 != null)
            eV2.remove(idLight1);
    }
    
    void addEdge(String idLight1, String idLight2) {
        system.get(idLight1).add(idLight2);
        system.get(idLight2).add(idLight1);
    }

    int countEdge(String light) {
        return system.get(light).size();
    }

    int countLights() {
        return system.size();
    }

    String getFirstLight() {
        return system.keySet().toArray()[0].toString();
    }

    String[] firstLine() {
        int lengthSides = (int) Math.sqrt(this.countLights());
        String[] line = new String[lengthSides];
        line[0] = findOneCorner();
        line[1] = this.system.get(line[0]).getFirst();
        int index;
        boolean notFound;
        String candidate = "No item";
        for (int k = 2; k < lengthSides; k++) {
            index = 0;
            notFound = true;
            while (notFound) {
                candidate = this.system.get(line[k - 1]).get(index);
                if (!candidate.equals(line[k - 2]) && countEdge(candidate) < 4) {
                    notFound = false;
                }
                index++;
            }
            line[k] = candidate;
        }
        return line;
    }

    String[] anyLine(String[] previousLine, String otherFirstCandidate) {
        int lengthSides = (int) Math.sqrt(this.countLights());
        String[] line = new String[lengthSides];
        int index = 0;
        boolean notFound = true;
        String candidate = "No item";
        while (notFound) {
            candidate = this.system.get(previousLine[0]).get(index);
            if (!candidate.equals(previousLine[1]) && !candidate.equals(otherFirstCandidate)) {
                notFound = false;
            }
            index++;
        }
        line[0] = candidate;
        for (int k = 1; k < lengthSides; k++) {
            index = 0;
            notFound = true;
            while (notFound) {
                candidate = this.system.get(previousLine[k]).get(index);
                if (!candidate.equals(previousLine[k - 1]) && this.system.get(line[k - 1]).contains(candidate)) {
                    notFound = false;
                }
                index++;
            }
            line[k] = candidate;
        }
        return line;
    }

    String[][] toMatrix() {
        int lengthSides = (int) Math.sqrt(this.countLights());
        String[][] matrix = new String[lengthSides][lengthSides];
        String[] line = this.firstLine();
        matrix[0] = line;
        String otherFirstCandidate = null;
        for (int k = 1; k < lengthSides; k++) {
            line = anyLine(line, otherFirstCandidate);
            matrix[k] = line;
            otherFirstCandidate = matrix[k - 1][0];
        }
        return matrix;
    }

    String findOneCorner() {
        for (Map.Entry<String, List<String>> light : this.system.entrySet()) {
            if (this.countEdge(light.getKey()) == 2) {
                return(light.getKey());
            }
        }
        return null;
    }
}
