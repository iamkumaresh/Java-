
public class OOPS2 {
    public static void main(String[] args) {
        // Fish fish1 = new Fish();
        // fish1.eat();

        // Calculator calc = new Calculator();
        // System.out.println(calc.sum((float)2.5, (float)3.5));

        // Dear dear = new Dear();
        // dear.eat();

        // Horse h = new Horse();
        // h.eat();

        // Chicken ch = new Chicken();
        // ch.eat();
        // ch.walk();

        Queen q = new Queen();
        q.moves();
    }
}

// Base Class

class Animal{
    String color;

    void eat() {
        System.out.println("Eats anything");
    }

    void breathe() {
        System.out.println("breathes");
    }
}

class Dear extends Animal{
    void eat() {
        System.out.println("Eats Grass");
    }
}

class Mammal extends Animal{
    int legs;
}

class Dog extends Mammal {
    String breed;
}

// Derived Class 
// class Fish extends Animal {
//     int fins;
//     void swim() {
//         System.out.println("Swims in water");
//     }
// }

// Method Overloading

class Calculator {
    int sum(int a, int b) {
        return a+b;
    }
    float sum (float a, float b) {
        return a+b;
    }
    int sum (int a, int b, int c) {
        return a+b+c;
    }
}

// Abstract Classes

abstract class Animaaal {
    String color;

    Animaaal() {
        color="Brown";
    }
    void eat() {
        System.out.println("Animal Eats");
    }

    abstract void walk();
}

class Horse extends Animaaal {
    void changeColor() {
        color = "Dark Brown";
    }
    void walk() {
        System.out.println("Walks on four Legs");
    }
}

class Chicken extends Animaaal {
    void changeColor() {
        color = "Yellow";
    }
    void walk() {
        System.out.println("Walks on 2 legs");
    }
}

// Interfaces 
interface ChessPlayer {
    void moves();
}

class Queen implements ChessPlayer {
    public void moves() {
        System.out.println("up,down,left,right,diagonal (in all 4 direction)");
    }
}

class Rook implements ChessPlayer {
    public void moves() {
        System.out.println("up,down,left,right");
    }
}

class King implements ChessPlayer {
    public void moves() {
        System.out.println("up,down,left,right,diagonal - (by one step)");
    }
}

// Multiple Inheritance 

interface Herbivore {

}

interface Carnivore {

}

class Bear implements Herbivore, Carnivore {

}

// Static Keyword 

class Student {
    String name;
    int roll;
    static String schoolName;

    void setName(String name) {
        this.name = name;
    }
    String getName(String name) {
        return this.name;
    }
}

// Super Keyword 