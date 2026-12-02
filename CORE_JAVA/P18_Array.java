package CORE_JAVA;

import java.util.Arrays;

/**
 * 18. 1D ARRAY IN JAVA (6 Examples: Easy to Hard)
 */
public class P18_Array {

    public static void main(String[] args) {
        // Example 1 (Easy): Declare, initialize, and print array
        int[] nums = {10, 20, 30, 40, 50};
        System.out.println("Ex1: Array = " + Arrays.toString(nums));

        // Example 2 (Easy): Sum and Average of elements
        int sum = 0;
        for (int n : nums) sum += n;
        System.out.println("Ex2: Sum = " + sum + ", Average = " + (sum / (double) nums.length));

        // Example 3 (Medium): Find Maximum and Minimum element
        int[] scores = {45, 89, 12, 99, 34, 67};
        int max = scores[0], min = scores[0];
        for (int s : scores) {
            if (s > max) max = s;
            if (s < min) min = s;
        }
        System.out.println("Ex3: Max = " + max + ", Min = " + min);

        // Example 4 (Medium): Reverse an array in-place
        int[] arr = {1, 2, 3, 4, 5, 6};
        for (int left = 0, right = arr.length - 1; left < right; left++, right--) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
        }
        System.out.println("Ex4: Reversed in-place = " + Arrays.toString(arr));

        // Example 5 (Hard): Second Largest Element in a single pass
        int[] data = {12, 35, 1, 10, 34, 1};
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int val : data) {
            if (val > first) {
                second = first;
                first = val;
            } else if (val > second && val != first) {
                second = val;
            }
        }
        System.out.println("Ex5: Second Largest = " + second);

        // Example 6 (Hard): Binary Search on a sorted array
        int[] sorted = {5, 12, 18, 25, 33, 47, 59};
        int target = 33;
        int low = 0, high = sorted.length - 1, foundIdx = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (sorted[mid] == target) {
                foundIdx = mid;
                break;
            } else if (sorted[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        System.out.println("Ex6: Binary search for " + target + " -> index " + foundIdx);
    }
}
