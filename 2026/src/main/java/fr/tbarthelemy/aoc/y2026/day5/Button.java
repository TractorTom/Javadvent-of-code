package fr.tbarthelemy.aoc.y2026.day5;

public class Button {
    int a;
    int b;
    String type;

    Button(String type) {
        this.type = type;
    }

    Button(int a, String type) {
        this.a = a;
        this.type = type;
    }

    Button(int a, int b, String type) {
        this.a = a;
        this.b = b;
        this.type = type;
    }
}
