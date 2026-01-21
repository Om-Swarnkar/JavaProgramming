
import java.util.Scanner;

public class big {
    public static void main(String[] args) {
        System.out.println("Enter two numbers");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if (a>b) {
            System.out.println(a+" is the gretest number then "+b);
        } 
        else{
            System.err.println(b+" is the greatest number then "+a);
        }
        sc.close();

    }
}
