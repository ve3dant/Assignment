//Take name as input and print a greeting message for that particular name.
package Assignments;

import java.util.Scanner;

public class Inputs {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String Name = sc.nextLine();
        System.out.println("Good Evening "+Name);
    }
}
