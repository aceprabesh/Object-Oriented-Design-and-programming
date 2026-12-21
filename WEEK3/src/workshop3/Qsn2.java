package workshop3;

public class Qsn2 {

    public Qsn2() {
        // Constructor
    }

    public static void main(String[] args) {

        // Declare and initialize the array
        double[] numbers = {10.5, 20.0, 15.5, 30.0, 24.0};

        // Variable to store the sum
        double sum = 0;

        // Calculate the sum
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Calculate the average
        double average = sum / numbers.length;

        // Display the results
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
    }
}