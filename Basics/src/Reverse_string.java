import java.util.Scanner;

public class Reverse_string {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        String rev = "";
        StringBuilder reversed = new StringBuilder(str);
        reversed.reverse();
        System.out.println(reversed);
    }
}
