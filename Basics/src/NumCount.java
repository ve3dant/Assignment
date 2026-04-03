import java.util.Scanner;

//import java.util.Scanner;
//
//public class NumCount {
//    public static void main() {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int numcount = sc.nextInt();
//        int count = 0;
//
//        while ( n > 0){
//            int rem = n % 10;
//                    if(rem == numcount){
//                        count++;
//                    }
//            n= n / 10;
//
//        }
//        System.out.println(count);
//    }
//}
public class NumCount{
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n==0){
            System.out.println(1);
            return;
        }
        int count =0;
        while(n!=0){
            n = n/10;
            count++;
        }
        System.out.println(count);
}
}