// To find sum till number n by user
package Week1_Basics;
import java.util.Scanner;

public class Sum_To_n {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        System.out.println("Sum of numbers from 1 to " + n + " = " + sum);
    }
}
