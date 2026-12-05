
import java.util.Scanner;

// Time: O(n), Space: O(1)
public class OddAndEvenCount {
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
            int evenCount = 0;
            int oddCount = 0;

            for (int i = 0; i < n; i++) {
                if (arr[i] % 2 == 0) {
                    evenCount += 1;
                } else {
                    oddCount += 1;
                }
            }
            System.out.println("Even : " + evenCount);
            System.out.println("Odd : " + oddCount);

        }
        sc.close();
    }
}
