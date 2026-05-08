package Java_basic.Loops.ForLoops;

import java.util.Scanner;

public class Palindrom {
    public static void main(String[] args){
        System.out.println("Enter the number to check palindrom no: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int original = n;
        int rev = 0;

        for(; n !=0; n = n / 10){
            int digit = n % 10;
            rev = rev * 10 + digit;

        }
        if (original == rev)
            System.out.println("Number is Palindrom");
        else
            System.out.println("Not a Palindrom");

    }
}
