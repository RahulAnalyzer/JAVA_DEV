package Java_basic.Conrol_statement;

import java.util.Scanner;

public class VowelCheck {
    public static void main(String[] args){
        System.out.println("Enter the String to Check: ");
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        switch (ch){
            case 'a': case 'e': case 'i': case 'o': case 'u':
            case 'A': case 'E': case 'I': case 'O': case 'U':
                System.out.println("Vowel");
                break;
            default:
                System.out.println("Consonant");

        }
    }
}
