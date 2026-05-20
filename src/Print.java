//Print all numbers from one to n using a while loop using scanner

import java.util.Scanner;

public class Print {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 1, n;
        n = sc.nextInt();
        while (i <= n) {
            System.out.print(i + " ");
            i++;
        }
    }
}
