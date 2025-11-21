import java.util.*;

// Enum
enum Level {
    LOW, MEDIUM, HIGH
}

// Interface
interface Animal {
    void sound();
}

// Abstract class
abstract class Shape {
    abstract void draw();
}

// Inheritance
class Dog implements Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}

// Polymorphism
class Circle extends Shape {
    void draw() {
        System.out.println("Drawing Circle");
    }
}

// Main class
public class JavaBasicsDemo {

    // Static variable
    static String course = "Java Programming";

    // Instance variable
    int number = 10;

    // Constructor
    public JavaBasicsDemo() {
        System.out.println("Constructor called");
    }

    // Method Overloading
    void greet() {
        System.out.println("Hello!");
    }
    void greet(String name) {
        System.out.println("Hello " + name);
    }

    public static void main(String[] args) {

        // Object creation
        JavaBasicsDemo obj = new JavaBasicsDemo();
        obj.greet();
        obj.greet("Rajitha");

        // Access static variable
        System.out.println("Course: " + JavaBasicsDemo.course);

        // Access instance variable
        System.out.println("Instance number: " + obj.number);

        // Enum usage
        Level lvl = Level.HIGH;
        System.out.println("Level: " + lvl);

        // Interface + Inheritance
        Animal d = new Dog();
        d.sound();

        // Polymorphism
        Shape s = new Circle();
        s.draw();

        // Arrays
        int[] arr = {1, 2, 3};
        System.out.println("Array element: " + arr[1]);

        // Collections
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        System.out.println("Collection: " + list);

        // Exception handling
        try {
            int a = 10 / 0;
        } catch (Exception e) {
            System.out.println("Exception caught: " + e);
        }

        // Wrapper class + Autoboxing + Unboxing
        Integer x = 100; // autoboxing
        int y = x;       // unboxing
        System.out.println("Wrapper value: " + x + ", Primitive value: " + y);

        // Thread example
        Thread t = new Thread(() -> {
            System.out.println("Thread running...");
        });
        t.start();
        System.out.println("Branch feature-update change!");
    }
}
