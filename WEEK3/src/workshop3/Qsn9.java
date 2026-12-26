package workshop3;

// Box class
class Box {

    double width;
    double height;
    double depth;

    // No-argument constructor
    Box() {
        width = 10;
        height = 12;
        depth = 8;
    }

    // Constructor for cube
    Box(double length) {
        width = length;
        height = length;
        depth = length;
    }

    // Constructor for cuboid
    Box(double length, double breadth, double height) {
        width = length;
        depth = breadth;
        this.height = height;
    }

    // Method to calculate and print volume
    void getVolume() {
        double volume = width * height * depth;
        System.out.println("Volume = " + volume);
    }
}

public class Qsn9 {

    public Qsn9() {
        // Constructor
    }

    public static void main(String[] args) {

        // Cube
        Box cube = new Box(5);
        System.out.print("Cube: ");
        cube.getVolume();

        // Cuboid
        Box cuboid = new Box(10, 8, 12);
        System.out.print("Cuboid: ");
        cuboid.getVolume();

        // Default box
        Box defaultBox = new Box();
        System.out.print("Default Box: ");
        defaultBox.getVolume();
    }
}