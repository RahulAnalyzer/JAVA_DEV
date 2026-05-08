package Day_5;

import java.util.Scanner;

public class PowerOfTwo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N: ");
        int n = sc.nextInt();

        int power = 1;

        for(int i = 0; i <= n; i++) {

            System.out.println("2 ^ " + i + " = " + power);

            power = power * 2;
        }
    }
}
