
import java.util.Scanner;

public class searching {                     //Linear_Search
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the value of n ");
    int n=sc.nextInt();
    int[] arr=new int[n];
    
    System.out.println("Enter the Elements in array");
    for (int i = 0; i <n; i++) {
         arr[i]=sc.nextInt();
         
    }
        System.out.println("Enter the value of target ");
        int target=sc.nextInt();
        int flag=0;
        int pos = 0; 
        for (int i = 0; i <arr.length; i++) {
            if(arr[i]==target){
                //System.out.println("Element is searched");
                flag=1;
                pos = i;
                break; 
            }        
        }  
            if(flag==1){
                System.out.println("Element is found at : "+ pos );
            } 
            else{
                System.out.println("Element is not found.");
        }
        sc.close();
   
        
     }
    }

