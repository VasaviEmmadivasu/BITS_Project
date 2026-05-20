
import java.util.Scanner;

//Program to check if an array is palindrome or not
public class ArrPalin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[5];
        System.out.println("Enter 5 elements in the array:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        boolean isPalindrome=true;
        for(int i=0;i<arr.length/2;i++){
            if(arr[i]!=arr[arr.length-1-i]){
                isPalindrome=false;
                break;
            }
        }
        if(isPalindrome){
            System.out.println("The array is a palindrome.");
        }
        else{
            System.out.println("The array is not a palindrome.");
        }
    }
}
