import java.util.Scanner;

public class Methods{
    static void main() {
        double a,b;
        System.out.printf("%08.3f", add());

    }
    static double add(){
        Scanner sc = new Scanner(System.in);
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = a+b;
        return a+b;
    }
}