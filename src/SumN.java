//Find the sum of first n natural numbers using for loop using scanner

import java.util.Scanner;

public class SumN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,n,sum=0;
        System.out.println("Enter value of n:");
        n = sc.nextInt();
        for(i=1;i<=n;i++){
            sum += i;
        }
        System.out.println("The sum of first "+n+" natural numbers is: "+sum);
    }
}
