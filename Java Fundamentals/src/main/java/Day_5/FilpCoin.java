package Day_5;
import java.util.Random;
import java.util.Scanner;
public class FilpCoin {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter number of times to flip coin: ");
        int n = sc.nextInt();

        int heads = 0;
        int tails = 0;

        for(int i = 1; i <= n; i++) {

            double result = rand.nextDouble();

            if(result < 0.5) {
                heads++;
            } else {
                tails++;
            }
        }

        double headPercent = (heads * 100.0) / n;
        double tailPercent = (tails * 100.0) / n;

        System.out.println("Heads Percentage = " + headPercent);
        System.out.println("Tails Percentage = " + tailPercent);
    }
}
