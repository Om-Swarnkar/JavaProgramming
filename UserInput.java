
import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Value of N");
        int n = sc.nextInt();
        System.out.println("Entered value "+n);
        sc.close();
    }
    
}
