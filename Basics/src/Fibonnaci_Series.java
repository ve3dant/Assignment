import java.util.Scanner;

public class Fibonnaci_Series {
    public static void main() {
       int a = 0;
       int b = 1;
       int n;
       int count = 2;
       int temp;
       Scanner sc = new Scanner(System.in);
       n = sc.nextInt();
       if(n==0||n==1){
           System.out.println(n);
           return;
       }
       while (n >= count){
           temp = a+b;
           a=b;
           b= temp;
           count++;

       }
        System.out.println(b);
    }
}
