//To find which number is greater
package Week1_Basics;

import java.util.Scanner;

public class MaxofTwo {
    public static void main(String[] args) {
        System.out.println("Enter two numbers: ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a < b)
            System.out.println("Greater number is = " + b);
        else
            System.out.println("Greater number is =  " + a);
        }
    }
