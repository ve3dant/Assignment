import java.util.Scanner;
public class Reverse_Num {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        int rev = 0;
        while(num !=0){
             rev = rev*10 + num%10;
            num = num/10;
        }
        System.out.println(rev);
    }
}
