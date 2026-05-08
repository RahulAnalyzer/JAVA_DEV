package Java_basic.Loops.ForLoops;

import java.util.Scanner;

public class ReverseFor {
    public static void main(String[] args){
        System.out.println("Enter the Number to Reverse: ");
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int rev = 0;
        for(int i = 0; n != 0; n = n / 10){
            int digit = n % 10;
            rev  = rev * 10 + digit;
        }
        System.out.println("Reverse = " + rev);
    }
}
