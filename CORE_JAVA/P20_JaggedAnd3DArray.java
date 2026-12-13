
package CORE_JAVA;

/**
 * 20. JAGGED AND 3D ARRAYS (6 Examples: Easy to Hard)
 */
public class P20_JaggedAnd3DArray {

    public static void main(String[] args) {
        // Example 1 (Easy): Basic Jagged Array (rows with different lengths)
        int[][] jagged = new int[3][];
        jagged[0] = new int[] { 1, 2 };
        jagged[1] = new int[] { 3, 4, 5, 6 };
        jagged[2] = new int[] { 7, 8, 9 };

        System.out.println("Ex1 (Jagged Array):");
        for (int[] row : jagged) {
            for (int val : row)
                System.out.print(val + " ");
            System.out.println();
        }

        // Example 2 (Easy): Dynamic Jagged Array (Staircase pattern)
        int[][] stairs = new int[4][];
        for (int i = 0; i < stairs.length; i++) {
            stairs[i] = new int[i + 1];
            for (int j = 0; j <= i; j++) {
                stairs[i][j] = j + 1;
            }
        }
        System.out.println("\nEx2 (Staircase Jagged Array):");
        for (int[] row : stairs) {
            for (int val : row)
                System.out.print(val + " ");
            System.out.println();
        }

        // Example 3 (Medium): Jagged Array storing uneven student marks per subject
        int[][] marks = {
                { 85, 90 }, // Subject 1: 2 tests
                { 78, 82, 88, 91 }, // Subject 2: 4 tests
                { 95, 92, 89 } // Subject 3: 3 tests
        };
        System.out.println("\nEx3 (Average per subject in Jagged Array):");
        for (int i = 0; i < marks.length; i++) {
            int sum = 0;
            for (int m : marks[i])
                sum += m;
            System.out.printf("  Subject %d avg = %.2f%n", i + 1, sum / (double) marks[i].length);
        }

        // Example 4 (Medium): Basic 3D Array [depth][row][col]
        int[][][] cube = {
                { { 1, 2 }, { 3, 4 } },
                { { 5, 6 }, { 7, 8 } }
        };
        System.out.println("\nEx4 (3D Array element [1][0][1]): " + cube[1][0][1]);

        // Example 5 (Hard): Traversing and summing a 3D Array (2 floors, 2 rooms, 3
        // seats)
        int[][][] theater = new int[2][2][3];
        int seatNum = 1, totalSeats = 0;
        for (int f = 0; f < theater.length; f++) {
            for (int r = 0; r < theater[f].length; r++) {
                for (int s = 0; s < theater[f][r].length; s++) {
                    theater[f][r][s] = seatNum++;
                    totalSeats++;
                }
            }
        }
        System.out.println("Ex5: Populated 3D theater with " + totalSeats + " seats.");

        // Example 6 (Hard): Pascal's Triangle using a Jagged Array
        int rows = 5;
        int[][] pascal = new int[rows][];
        for (int i = 0; i < rows; i++) {
            pascal[i] = new int[i + 1];
            pascal[i][0] = 1;
            pascal[i][i] = 1;
            for (int j = 1; j < i; j++) {
                pascal[i][j] = pascal[i - 1][j - 1] + pascal[i - 1][j];
            }
        }
        System.out.println("\nEx6 (Pascal's Triangle):");
        for (int[] row : pascal) {
            for (int val : row)
                System.out.print(val + " ");
            System.out.println();
        }
    }
}
