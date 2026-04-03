//Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
package Assignments;

import java.util.Scanner;

public class Simple_Interest {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int Principal= sc.nextInt();
        int year = sc.nextInt();
        int Int_Rate = sc .nextInt();
        int Simple_int = (Principal*year*Int_Rate)/100;
        System.out.println(Simple_int);
    }
}
