package fr.tbarthelemy.aoc.y2026.day7;

import fr.tbarthelemy.aoc.common.reading.ReadInput;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Day7 {

    private static final Pattern fromPattern = Pattern.compile("^([a-zA-Z]+) is (\\+?-?\\d+),(\\+?-?\\d+) from ([a-zA-Z]+)$");
    private static final Pattern atPattern = Pattern.compile("^([a-zA-Z]+) is at (\\+?-?\\d+),(\\+?-?\\d+)$");
    private static final Pattern betweenPattern = Pattern.compile("^([a-zA-Z]+) is between ([a-zA-Z]+) and ([a-zA-Z]+)$");

    static void main() {
        String[] instructions = ReadInput.read(7);
        System.out.println(solvePart1(instructions));
        System.out.println(solvePart2(instructions));
    }

    static String solvePart1(String[] instructions) {
        double[] solution = findCoordinate("SHOVEL", instructions);
        return (int) solution[0] + "," + (int) solution[1];
    }

    static String solvePart2(String[] instructions) {
        double[] solution = findCoordinate("X", instructions);
        return (int) solution[0] + "," + (int) solution[1];
    }

    static double[] findCoordinate(String location, String[] instructions) {
        EquationSystem system = toEquationSystem(instructions);
        system.solve(location);
        Equation lastEquation = system.equations.getFirst();
        lastEquation.express(location);
        return lastEquation.sum();
    }

    static EquationSystem toEquationSystem(String[] instructions) {
        EquationSystem system = new EquationSystem();
        for (String instruction: instructions) {
            system.addEquation(toEquation(instruction));
        }
        return system;
    }

    static Equation toEquation(String instruction) {
        Equation equation = new Equation();
        Matcher m;

        m = atPattern.matcher(instruction);
        if (m.find()) {
            Term a = new Term(m.group(1), -1);
            equation.addTerm(a);
            equation.addTerm(new Term(new double[] {Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3))}));
        }
        m = fromPattern.matcher(instruction);
        if (m.find()) {
            equation.addTerm(new Term(m.group(1), -1));
            equation.addTerm(new Term(new double[] {Integer.parseInt(m.group(2)), Integer.parseInt(m.group(3))}));
            equation.addTerm(new Term(m.group(4), 1));
        }
        m = betweenPattern.matcher(instruction);
        if (m.find()) {
            equation.addTerm(new Term(m.group(1), -1));
            equation.addTerm(new Term(m.group(2), 0.5));
            equation.addTerm(new Term(m.group(3), 0.5));
        }

        return equation;
    }
}
