package Day_6;

import java.util.Scanner;
import java.util.Random;


public class StopWatchProgram {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Press Enter to Start Stopwatch");
        sc.nextLine();

        long start = System.currentTimeMillis();

        System.out.println("Press Enter to Stop Stopwatch");
        sc.nextLine();

        long end = System.currentTimeMillis();

        long elapsed = end - start;

        System.out.println("Elapsed Time = " + elapsed + " milliseconds");
    }

}
