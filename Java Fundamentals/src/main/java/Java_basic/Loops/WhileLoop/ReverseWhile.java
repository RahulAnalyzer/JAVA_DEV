package Java_basic.Loops.WhileLoop;

import java.util.Scanner;

public class ReverseWhile {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number to Reverse = ");

        int n = sc.nextInt();
        int rev = 0;

        while(n != 0){
            int digit = n % 10;
            rev = rev * 10 + digit;
            n = n / 10;
        }
        System.out.println("Reverse  = " + rev);

    }
}
