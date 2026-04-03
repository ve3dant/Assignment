//Take 2 numbers as input and print the largest number.
package Assignments;

import java.util.Scanner;

public class Largest {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a >= b) {
            System.out.println("a is bigger");
        } else {
            System.out.println("b is bigger");
        }
    }
}