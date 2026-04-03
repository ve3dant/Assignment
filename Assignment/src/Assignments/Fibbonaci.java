//Fibbo
package Assignments;

import java.util.Scanner;

public class Fibbonaci {
    static void  main() {
        Scanner sc = new Scanner(System.in);
        int a = 0;
        int b = 1;
        int temp;
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print(a + "\t");
            temp = a;
            a =b;
            b= a+temp;
        }
    }
}

