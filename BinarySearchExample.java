import java.util.*;

public class BinarySearchExample {

    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7, 9, 11}; // sorted array
        int target = 7;

        int left = 0;
        int right = arr.length - 1;

        while(left <= right) {
            int mid = (left + right) / 2;

            if(arr[mid] == target) {
                System.out.println("Element found at index: " + mid);
                return;
            }
            else if(arr[mid] < target) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        System.out.println("Element not found");
    }
}