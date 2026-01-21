
import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        System.out.println("Enter the value");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int fact=1;
        for (int i = 1; i <= a; i++) {
            fact*=i; // fact = fact*i = 1*1 = 1, fact = 1*2 =2, fact = 2*3=6, fact = 6*4 = 24, fact =24*5=120

        }
        System.out.println(fact);
    }
}
