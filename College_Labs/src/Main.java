import java.util.*;
import java.lang.*;
class  Student{
    int id;
    String name;
    Student(int id , String name){
        this.id =id;
        this.name = name;
    }
    void display(){
        System.out.println(id + " " + name);
    }
        }
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n : ");
        int n = sc.nextInt();
        Student[] s = new Student[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Id");
            int id= sc.nextInt();
            System.out.println("name");
            String name = sc.next();
            s[i] = new Student( id, name);
        }
        for (int i = 0; i < n; i++) {
            s[i].display();
        }

    }
}