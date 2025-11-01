//To get the table of a number n
package Week1_Basics;
import java.util.Scanner;

public class Table_of_n {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                for (int i = 1; i <= 10; i++) {
                    System.out.println(n + " x " + i + " = " + (n * i));
                }
           }
    }
