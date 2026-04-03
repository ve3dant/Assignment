import java.util.Scanner; public class Main{
    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your Name : ");
        String name = input.nextLine();
        System.out.println("Enter your Semester : ");
        int sem = input.nextInt();
        System.out.println("Enter your GPA : ");
        float gpa = input.nextFloat();
        System.out.println("Name : " + name);
        System.out.println("Semester: " + sem);
        System.out.println("GPA:" + gpa);
    }}