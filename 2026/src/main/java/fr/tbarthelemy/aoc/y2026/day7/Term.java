package fr.tbarthelemy.aoc.y2026.day7;

public class Term {
    String location;
    double weight;
    double[] coordinates;

    Term (String location, double weight) {
        this.location = location;
        this.weight = weight;
    }

    Term (double[] coordinates) {
        this.coordinates = coordinates;
        this.weight = 1;
    }

    Term (Term term) {
        this.location = term.location;
        this.weight = term.weight;
        this.coordinates = term.coordinates;
    }

    void multiplyBy(double weight) {
        this.weight = this.weight * weight;
    }

    void display() {
        if (this.location == null) {
            System.out.println("Terme : " + this.coordinates[0] + "," + this.coordinates[1] + " de poids " + this.weight);
        } else {
            System.out.println("Terme : " + this.location + " de poids " + this.weight);
        }
    }
}
