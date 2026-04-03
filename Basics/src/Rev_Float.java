import java.util.Scanner;

public class Rev_Float {
    static void main() {
        Scanner sc = new Scanner(System.in);
        double d = sc.nextDouble();
        int intpart = (int)(d);
        int decimalpart = (int) Math.round((Math.abs(d) - intpart) * 100);
        System.out.println(d);
        System.out.println(intpart);
        System.out.println(decimalpart);
    }
}