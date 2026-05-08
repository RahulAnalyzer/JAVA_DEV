package Day_5;

import java.util.Scanner;

public class HarmonicNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of N: ");
        int n = sc.nextInt();

        double harmonic = 0.0;

        for(int i = 1; i <= n; i++) {

            harmonic = harmonic + (1.0 / i);
        }

        System.out.println("Harmonic Value = " + harmonic);
    }
}
