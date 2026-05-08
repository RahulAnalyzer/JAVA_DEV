package Java_basic.Loops.ForLoops;

import java.util.Scanner;

public class SumFor {
    public static void main(String[] args){
        System.out.println("Enter the Number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int sum = 0;
        for(int i = 1; i <=n; i++){
            sum = sum + i;
        }
        System.out.println("Sum = " + sum);
    }
}
