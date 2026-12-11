import java.util.Scanner;

public class ArrayReversal {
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
            // Time: O(n), Space: O(1)
            System.out.println("Reversed using loop ");
            for (int j = arr.length - 1; j >= 0; j--) {
                System.out.print(arr[j] + " ");
            }
            System.out.println(" ");
            int left = 0;
            int right = arr.length - 1;
            // Time: O(n), Space: O(1)
            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
            System.out.println("in place revarsal ");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }

        }

        sc.close();
    }

}