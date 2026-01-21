
import java.util.Scanner;
public class bubble1 {
    public static void printArray(int arr[]){
       for (int i = 0; i < arr.length; i++) {
          System.out.println(arr[i]+""); 
       }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n=sc.nextInt();
        int[]arr=new int[n];
        System.out.println("Enter the array");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
          for (int i = 0; i < arr.length; i++) {
           for (int j = 0; j < arr.length-i-1; j++) {
               if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
               }
           }  
          }
           System.out.println("Sorted Array ");
           printArray(arr);

    }
}
