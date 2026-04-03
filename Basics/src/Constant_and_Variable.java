import java.util.Scanner;

public class Constant_and_Variable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter Integer : ");
        int a = sc.nextInt();
        System.out.print("enter Float : ");
        float b = sc.nextFloat();
        System.out.print("enter Double : ");
        double c = sc.nextDouble();
        System.out.print("enter Byte :");
        byte d = sc.nextByte();
        System.out.print("enter Char : ");
        char e =  sc.next().charAt(0);
        sc.nextLine();
        System.out.print("enter String : t");
        String str = sc.nextLine();
        boolean f = sc.hasNext();
        System.out.println(a+" "+b+" "+c+" "+d+" "+e+" " + str+ " " +f);
    }
}
