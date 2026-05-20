
import java.util.Scanner;

// search an element in an array use scanner to take input from user for array and element to be searched
public class Search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
        System.out.println("Enter 5 elements in the array:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the element to search:");
        int key=sc.nextInt();
        boolean found=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==key){
                found=true;
                break;
            }
        }
        if(found){
            System.out.println("Element found in the array.");
        }
        else{
            System.out.println("Element not found in the array.");
        }
    }
}
