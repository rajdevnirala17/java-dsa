import java.util.Scanner;

public class PrimeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long num = sc.nextLong();

        // Version 1: Time O(n), Space O(1)
        boolean isPrime1 = true;
        if (num < 2) {
            isPrime1 = false;
        } else {
            for (long i = 2; i < num; i++) {
                if (num % i == 0) {
                    isPrime1 = false;
                    break;
                }
            }
        }
        System.out.println("Version 1: " + num + " is " + (isPrime1 ? "prime" : "not prime"));

        // Version 2: Time O(sqrt(n)), Space O(1)
        boolean isPrime2 = true;
        if (num < 2) {
            isPrime2 = false;
        } else {
            for (long i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    isPrime2 = false;
                    break;
                }
            }
        }
        System.out.println("Version 2: " + num + " is " + (isPrime2 ? "prime" : "not prime"));

        sc.close();
    }
}