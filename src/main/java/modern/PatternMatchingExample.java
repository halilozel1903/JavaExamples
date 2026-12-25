package modern;

import java.util.List;
import java.util.concurrent.Executors;

/** Sealed types, record patterns, sequenced collections and virtual threads from Java 21. */
public class PatternMatchingExample {

    /** Only the listed records can be a shape, so a switch knows when it covers all of them. */
    sealed interface Shape permits Circle, Rectangle, Triangle {}

    record Circle(double radius) implements Shape {}

    record Rectangle(double width, double height) implements Shape {}

    record Triangle(double base, double height) implements Shape {}

    /** Takes the records apart. A new shape without a case here does not compile. */
    static double area(Shape shape) {
        return switch (shape) {
            case Circle(double radius) -> Math.PI * radius * radius;
            case Rectangle(double width, double height) -> width * height;
            case Triangle(double base, double height) -> base * height / 2;
        };
    }

    static String describe(Object value) {
        return switch (value) {
            case null -> "nothing";
            case Integer number when number < 0 -> "a negative number";
            case Integer number -> "the number " + number;
            case String text -> "text with " + text.length() + " characters";
            case Shape shape -> "a shape with an area of %.2f".formatted(area(shape));
            default -> "something else";
        };
    }

    public static void main(String[] args) throws Exception {
        for (var shape : List.of(new Circle(1), new Rectangle(2, 3), new Triangle(4, 5))) {
            System.out.printf("%s: %.2f%n", shape, area(shape));
        }

        for (var value : new Object[] {-5, 42, "Java", new Rectangle(1, 2), 1.5, null}) {
            System.out.println(value + " is " + describe(value));
        }

        var cities = List.of("Istanbul", "Ankara", "Izmir");
        System.out.println(cities.getFirst() + ", " + cities.getLast() + ", " + cities.reversed());

        // A virtual thread is cheap, so each task can have its own.
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            var tasks = cities.stream().map(city -> executor.submit(city::length)).toList();
            for (int i = 0; i < tasks.size(); i++) {
                System.out.println(cities.get(i) + " has " + tasks.get(i).get() + " letters");
            }
        }
    }
}
