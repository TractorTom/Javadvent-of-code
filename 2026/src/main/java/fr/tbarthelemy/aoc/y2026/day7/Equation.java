package fr.tbarthelemy.aoc.y2026.day7;

import java.util.ArrayList;
import java.util.List;

public class Equation {
    List<Term> terms;

    Equation(List<Term> terms) {
        this.terms = terms;
    }

    Equation() {
        this.terms = new ArrayList<>();
    }

    void addTerm(Term term) {
        this.terms.add(term);
    }

    void replaces(String location, Equation equation) {
        if (this.contains(location)) {
            double weight = this.getWeight(location);
            this.removeLocation(location);
            this.multiplyBy(1.0/weight);
            for (Term term: equation.terms) {
                this.addTerm(new Term(term));
            }
        }
    }

    boolean contains(String location) {
        for (Term term : this.terms) {
            if (term.location != null && term.location.equals(location)) {
                return true;
            }
        }
        return false;
    }

    List<String> getLocations() {
        List<String> listOfLocation = new ArrayList<>();
        for (int k = 0; k < this.terms.size(); k++) {
            if (this.terms.get(k).location != null) {
                listOfLocation.add(this.terms.get(k).location);
            }
        }
        return listOfLocation;
    }

    int countLocation() {
        int count = 0;
        for (Term term : this.terms) {
            if (term.location != null) {
                count++;
            }
        }
        return count;
    }

    int countTerms() {
        return this.terms.size();
    }

    double getWeight(String location) {
        double weight = 0;
        for (Term term : this.terms) {
            if (term.location != null && term.location.equals(location)) {
                weight += term.weight;
            }
        }
        return weight;
    }

    void express(String location) {
        double weight = this.getWeight(location);
        this.removeLocation(location);
        this.multiplyBy(1.0/-weight);
    }

    void multiplyBy(double weight) {
        for (int k = 0; k < this.countTerms(); k++) {
            this.terms.get(k).multiplyBy(weight);
        }
    }

    int countOccurrences(String location) {
        int count = 0;
        for (Term term : this.terms) {
            if (term.location != null && term.location.equals(location)) {
                count++;
            }
        }
        return count;
    }

    void clean() {
        double weight;
        for (String location: this.getLocations()) {
            weight = this.getWeight(location);
            if (weight == 0) {
                this.removeLocation(location);
            } else if (countOccurrences(location) > 1) {
                this.removeLocation(location);
                this.addTerm(new Term(location, weight));
            }
        }
    }

    void removeLocation(String location) {
        for (int k = this.terms.size() - 1; k >= 0; k--) {
            if (this.terms.get(k).location != null && this.terms.get(k).location.equals(location)) {
                this.terms.remove(k);
            }
        }
    }

    double[] sum() {
        double[] coordinates = {0, 0};
        for (Term term : this.terms) {
            if (term.location != null) {
                throw new RuntimeException("Il reste des localisations.");
            }
            coordinates[0] += term.weight * term.coordinates[0];
            coordinates[1] += term.weight * term.coordinates[1];
        }
        return coordinates;
    }

    void display() {
        System.out.println("Equation:");
        for (Term term : this.terms) {
            term.display();
        }
    }
}
