
public class PascalTriangelGenerator {

    public static void main(String[] args) {
        int totalRows = 8;

        for (int i = 0; i < totalRows; i++) {
            
            for (int s = 0; s < totalRows - i - 1; s++) {
                System.out.print("   ");
            }

            int val = 1;
            for (int j = 0; j <= i; j++) {
                System.out.printf("%6d", val);
                
                val = val * (i - j) / (j + 1);
            }
            System.out.println();
        }
    }
}
