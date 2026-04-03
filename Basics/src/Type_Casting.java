import java.util.Scanner;

public class Type_Casting {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x;
        x= sc.nextInt();
        float f = (float)(x);
        byte b = (byte)(x);  // a%b
        System.out.printf("%.3f\n", f);
        System.out.println(b);
        int a = 'a';
        System.out.println(a);
    }
}
