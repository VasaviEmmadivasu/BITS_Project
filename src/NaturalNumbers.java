import java.util.Scanner;

public class NaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i,n;
        System.out.println("Enter value of n:");
        n = sc.nextInt();
        for(i=0;i<=n;i++){
            System.out.println(i);
        }
        
    }
}
