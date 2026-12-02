package CORE_JAVA;

/**
 * 19. MULTIDIMENSIONAL ARRAY (2D Arrays)
 * Demonstrates creation, traversal, row/col sums, transpose, and matrix multiplication.
 */
public class P19_MultidimensionalArray {

    public static void main(String[] args) {
        // Example 1: 2D Array initialization and printing
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Ex1: 3x3 Matrix:");
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }

        // Example 2: Sum of all elements & Diagonal sum
        int total = 0, diagSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                total += matrix[i][j];
                if (i == j) diagSum += matrix[i][j];
            }
        }
        System.out.println("\nEx2: Total Sum = " + total + ", Main Diagonal Sum = " + diagSum);

        // Example 3: Matrix Transpose (rows become columns)
        int[][] transpose = new int[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
        System.out.println("\nEx3: Transpose:");
        for (int[] row : transpose) {
            for (int val : row) System.out.print(val + "\t");
            System.out.println();
        }

        // Example 4: Matrix Addition
        int[][] a = {{1, 2}, {3, 4}};
        int[][] b = {{5, 6}, {7, 8}};
        int[][] sum = new int[2][2];
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sum[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("\nEx4: 2x2 Matrix Addition:");
        for (int[] row : sum) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }
    }
}
