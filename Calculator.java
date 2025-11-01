//Calculator with basic operations
package Week1_Basics;
import java.util.*;

public class Calculator { public static void main(String[] args) {
    System.out.println("Enter two numbers: ");
    Scanner sc = new Scanner(System.in);
    double a = sc.nextInt();
    double b = sc.nextInt();
    System.out.println("Enter operation: ");
    char op = sc.next().charAt(0);

    switch (op) {
        case '+':
            System.out.println(a + b);
            break;
        case '-':
            System.out.println(a - b);
            break;
        case '*':
            System.out.println(a * b);
            break;
        case '/':
            System.out.println(a / b);
            break;
        case '%':
            System.out.println(a % b);
            break;
        default:
            System.out.println("Invalid Operator");
    }
  }
}
