import java.util.Scanner;

// Time: O(n), Space: O(n)
public class ReadAndPrintArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Size must be at least 1");
        } else {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) // arr.length also valid
            {
                System.out.print("Enter element " + (i + 1) + " : ");
                arr[i] = sc.nextInt();
            }
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
        sc.close();
    }
}
