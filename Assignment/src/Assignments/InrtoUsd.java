//Input currency in rupees and output in USD.
package Assignments;

import java.util.Scanner;

public class InrtoUsd {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double inr = sc.nextDouble();
        double usd = inr*92.66;
        System.out.printf("%.4f",usd);
    }
}
