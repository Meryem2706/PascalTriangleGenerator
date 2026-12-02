/*
 * Lab 2 - Task 3
 * Generating Pascal's Triangle using combinations up to row 8.
 */
public class Lab2Task3 {

    public static void main(String[] args) {
        int totalRows = 8;

        for (int i = 0; i < totalRows; i++) {
            // Space offset for pyramid alignment
            for (int s = 0; s < totalRows - i - 1; s++) {
                System.out.print("   ");
            }

            int val = 1;
            for (int j = 0; j <= i; j++) {
                System.out.printf("%6d", val);
                // Compute next element inline to avoid large factorial calculations
                val = val * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}