
import java.util.Scanner;

public class binarysearch {


    public static int Binary(int[] arr , int target ){
    int low=0;
    int high=arr.length-1;
    while(low<=high){
        int mid=low+(high-low)/2;

        if(arr[mid] == target){
            return mid;
        }

        else if(target > arr[mid]){
            low = mid+1;
        }else{
            high = mid-1;
        }
    }
      return -1;

    }
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the value of  n");

    int n=sc.nextInt();
    int[] arr=new int[n];
    System.out.println("Enter the shorted Element");
    for (int i = 0; i < n; i++) {
       arr[i]=sc.nextInt();

    }   
    System.out.println("Enter the target Elemnt");
   int target=sc.nextInt();

    int result=Binary(arr, target);

    if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }

        sc.close();
} 



}
