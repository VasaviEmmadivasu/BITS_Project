
import java.util.Scanner;

public class Amstrong2 {
    public static boolean solution(int num){
        int temp=num;
        int count=0;
        while(temp!=0){
            count++;
            temp=temp/10;
        }

        temp=num;
        double result=0;
        while(temp!=0){
            int digit=temp%10;
            result=result+Math.pow(digit, count);
            temp=temp/10;
        }
        System.out.println(result+" "+num);
        return result==num;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        boolean res=solution(n);
        if(res){
            System.out.println("It is an Armstrong number.");
        } else {
            System.out.println("It is not an Armstrong number.");
        }
    }
}
