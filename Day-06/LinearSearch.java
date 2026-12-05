import java.util.Scanner;

// Time: bestcase = O(1) worst case = O(n) Space: O(1)
public class LinearSearch {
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
            System.out.print("Enter the element to find : ");
            int check = sc.nextInt();
            int index = -1;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == check) {
                    index = i;
                    break;
                }
            }
            if (index == -1) {
                System.out.println(" Element not found ");
            } else {
                System.out.println("Element Found at index : " + index);
            }
        }
        sc.close();
    }
}
