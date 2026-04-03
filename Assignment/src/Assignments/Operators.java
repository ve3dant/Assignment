//Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)
package Assignments;

import java.util.Scanner;

public class Operators {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        char operator = sc.next().trim().charAt(0);
        int operation;
        if (operator == '+') {
            operation = a + b;System.out.println(operation);
        } else if (operator == '-') {
            operation = a - b;System.out.println(operation);
        } else if (operator == '*') {
            operation = a * b;System.out.println(operation);
        } else if (operator == '/') {
            operation = a / b;System.out.println(operation);
        } else {
            System.out.println("Invalid operation");
        }

    }
}