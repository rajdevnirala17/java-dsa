import java.util.Scanner;
// Time: O(n), Space: O(n)
public class SumAndAverage {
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
            long sum = 0;
            for (int i = 0; i < n; i++) {
                sum = sum + arr[i];
            }
            double average = (double) sum / n;
            System.out.println("Sum is : " + sum + " and Average is : " + average);

        }
        sc.close();
    }

}
