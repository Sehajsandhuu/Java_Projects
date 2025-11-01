//asking marks and giving feedback
package Week1_Basics;
import java.util.Scanner;

public class Marks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.println("Enter 0 or 1:");
            n = sc.nextInt();

            switch (n) {
                case 1:
                    System.out.println("Enter your Marks:");
                    int m = sc.nextInt();

                    if (m >= 90 && m <= 100) {
                        System.out.println("This is good");
                    } else if (m >= 60 && m <= 89) {
                        System.out.println("This is also good");
                    } else if (m >= 0 && m <= 59) {
                        System.out.println("This is good as well");
                    } else {
                        System.out.println("Invalid input. Enter between 0 and 100");
                    }
                    break;

                case 0:
                    System.out.println("Stop");
                    break;

                default:
                    System.out.println("Invalid input");
            }

        } while (n != 0);

        sc.close();
    }
}
