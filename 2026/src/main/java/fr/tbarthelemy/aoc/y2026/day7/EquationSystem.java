package fr.tbarthelemy.aoc.y2026.day7;

import java.util.ArrayList;
import java.util.List;

public class EquationSystem {
    List<Equation> equations;

    EquationSystem(List<Equation> equations) {
        this.equations = equations;
    }

    EquationSystem() {
        this.equations = new ArrayList<>();
    }

    void solve(String locationToFind) {
        int index = 0;
        Equation chosenEquation;
        String chosenLocation;

        while (this.getNbEquations() > 1) {
            chosenEquation = this.equations.get(index);
            if (chosenEquation.contains(locationToFind)) {
                index++;
            } else if (chosenEquation.countLocation() == 0) {
                this.equations.remove(index);
            } else {
                chosenLocation = chosenEquation.getLocations().getFirst();
                chosenEquation.express(chosenLocation);
                for (int k = 0; k < this.getNbEquations(); k++) {
                    if (k != index) {
                        this.equations.get(k).replaces(chosenLocation, chosenEquation);
                    }
                }
                this.equations.remove(index);
                this.clean();
            }
        }
    }

    int getNbEquations() {
        return this.equations.size();
    }

    void addEquation(Equation equation) {
        this.equations.add(equation);
    }

    void clean() {
        for (Equation equation: this.equations) {
            equation.clean();
        }
    }

    void display() {
        System.out.println("System:");
        for (Equation equation : this.equations) {
            equation.display();
        }
    }
}
