package workshop3;

public class Qsn1 {

    public Qsn1() {
        // Constructor
    }

    public static void main(String[] args) {

        // Declare and initialize the array
        int[] numbers = {10, 20, 30, 40, 50};

        // Print array elements in reverse order
        System.out.println("Array elements in reverse order:");

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.println(numbers[i]);
        }
    }
}