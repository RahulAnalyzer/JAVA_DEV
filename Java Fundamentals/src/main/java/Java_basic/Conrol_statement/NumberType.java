package Java_basic.Conrol_statement;

import java.util.Scanner;

public class NumberType {
    public static  void main(String[] args){
        System.out.println("Enter the Number");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if(num == 1 ) System.out.println("Unit");
        else if (num == 10 ) System.out.println("Ten");
        else if (num == 100 ) System.out.println("Hundred");
        else if (num == 1000 ) System.out.println("Thousand");
        else System.out.println("Invalid");
    }
}
