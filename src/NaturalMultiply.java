import java.util.Scanner;

public class NaturalMultiply {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,rev=0,rem,mul=1;
        System.out.println("Enter a number:");
        n=sc.nextInt();
        while(n!=0){
            rem=n%10;
            mul=mul*rem;
            n=n/10;
        }
        System.out.println("Product of the digits is: " + mul);
    }
}