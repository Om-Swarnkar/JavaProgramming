
// import java.util.Scanner;

// public class swap {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.err.println("Enter the value /n");
//         int a=sc.nextInt();
//         int b=sc.nextInt();
//         System.out.println("After Swapping");
//         int temp=a;
//         a=b;
//         b=temp;
//         System.out.println(a);
//         System.out.println(b);
//         sc.close();


//     }
// }


import java.util.Scanner;

 public class swap {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.err.println("Enter the value /n");
         int a=sc.nextInt();
         int b=sc.nextInt();
         System.out.println("After Swapping");
        a=a+b;
        b=a-b;
        a=a-b;
        
        System.out.println(a);
         System.out.println(b);
       sc.close();


     }
 }
