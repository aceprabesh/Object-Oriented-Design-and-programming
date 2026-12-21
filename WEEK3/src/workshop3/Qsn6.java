package workshop3;

// Lamp class
class Lamp {

    // Attribute
    boolean isOn;

    // Method to turn on the lamp
    void turnOn() {
        isOn = true;
        System.out.println("Lamp is ON: " + isOn);
    }

    // Method to turn off the lamp
    void turnOff() {
        isOn = false;
        System.out.println("Lamp is ON: " + isOn);
    }
}

public class Qsn6 {

    public static void main(String[] args) {

        // Create a Lamp object
        Lamp lamp = new Lamp();

        // Turn on the lamp
        lamp.turnOn();

        // Turn off the lamp
        lamp.turnOff();
    }
}