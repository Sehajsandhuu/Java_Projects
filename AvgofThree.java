// To find average of three Numbers
package Week1_Basics;
import java.util.*;

public class AvgofThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers = ");
        double n = sc.nextInt();
        double m = sc.nextInt();
        double k = sc.nextInt();

        System.out.println((n + m + k) / 3.0);
    }
}
