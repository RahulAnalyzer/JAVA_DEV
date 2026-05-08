package Day_6;

import java.util.Random;
import java.util.Scanner;

public class CouponNumber {
    static int getRandomNumber(int n) {

        Random rand = new Random();

        return rand.nextInt(n);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of distinct coupons: ");
        int n = sc.nextInt();

        boolean[] found = new boolean[n];

        int distinct = 0;
        int totalRandom = 0;

        while(distinct < n) {

            int random = getRandomNumber(n);

            totalRandom++;

            if(!found[random]) {

                found[random] = true;

                distinct++;
            }
        }

        System.out.println("Total random numbers generated = " + totalRandom);
    }
}
