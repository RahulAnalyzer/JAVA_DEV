package Day_9;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AddressBook addressBook = new AddressBook();

        System.out.println("Welcome to Address Book Program");

        while(true) {

            System.out.println("\n----- MENU -----");

            System.out.println("1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch(choice) {

                case 1:
                    addressBook.addContact();
                    break;

                case 2:
                    addressBook.displayContacts();
                    break;

                case 3:
                    addressBook.editContact();
                    break;

                case 4:
                    addressBook.deleteContact();
                    break;

                case 5:
                    System.out.println("Exiting Program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
