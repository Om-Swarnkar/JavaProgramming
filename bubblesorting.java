
import java.util.Scanner;

public class bubblesorting {
    public static void printArray(int arr[]){
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]+"");
        }
            System.out.println();
    }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of Array");
    int n=sc.nextInt();
    int[]arr=new int[n];
    System.err.println("Enter the Array");
    for (int i = 0; i < n; i++) {
        arr[i]=sc.nextInt();
        
    }
    //Bubble sort

    for (int i = 0; i < arr.length; i++) {
        for (int j = 0; j < arr.length-i-1; j++) {
            if(arr[j]>arr[j+1]){
                //swap
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
    System.err.println("The sorted Array is");
    printArray(arr);
}
}

//  [Short Way Of Sorting Array]

// import java.util.*;
// class Main {
//     public static void main(String[] args) {
//         int[] arr = {1,7,2,56,78, 90};
//         Arrays.sort(arr); 
//         System.out.println(Arrays.toString(arr));
        
//     }
// }
