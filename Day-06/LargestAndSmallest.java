import java.util.Scanner;

public class LargestAndSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Size must be at least 1");
        } else {
            int[] arr = new int[n];
            // arr.length also valid
            for (int i = 0; i < n; i++) {
                System.out.print("Enter element " + (i + 1) + " : ");
                arr[i] = sc.nextInt();
            }
            int max = arr[0];
            int min = arr[0];
            // Time: O(n), Space: O(1)
            for (int i = 1; i < n; i++) {
                if (arr[i] > max) {
                    max = arr[i];
                } else if (arr[i] < min) {
                    min = arr[i];
                }
            }
            System.out.println("Largest Element is : " + max);
            System.out.println("Smallest element is : " + min);

        }
        sc.close();
    }
}