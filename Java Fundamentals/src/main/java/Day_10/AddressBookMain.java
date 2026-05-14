package Day_10;

import java.util.HashMap;
import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Dictionary of Address Books
        HashMap<String, AddressBook> addressBooks = new HashMap<>();

        System.out.println("Welcome to Address Book Program");

        while(true) {

            System.out.println("\n------ MAIN MENU ------");

            System.out.println("1. Create Address Book");
            System.out.println("2. Open Address Book");
            System.out.println("3. Show All Address Books");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch(choice) {

                // Create New Address Book
                case 1:

                    System.out.print("Enter Address Book Name: ");

                    String bookName = sc.nextLine();

                    addressBooks.put(bookName, new AddressBook());

                    System.out.println("Address Book Created");

                    break;

                // Open Existing Address Book
                case 2:

                    System.out.print("Enter Address Book Name: ");

                    String openBook = sc.nextLine();

                    AddressBook book = addressBooks.get(openBook);

                    if(book == null) {

                        System.out.println("Address Book Not Found");

                    } else {

                        manageAddressBook(book, sc);
                    }

                    break;

                // Display All Address Books
                case 3:

                    System.out.println("Available Address Books:");

                    for(String name : addressBooks.keySet()) {

                        System.out.println(name);
                    }

                    break;

                // Exit
                case 4:

                    System.out.println("Exiting Program");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }

    // Manage Contacts Inside Address Book
    public static void manageAddressBook(AddressBook book, Scanner sc) {

        while(true) {

            System.out.println("\n---- ADDRESS BOOK MENU ----");

            System.out.println("1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Back");

            System.out.print("Enter Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch(choice) {

                case 1:
                    book.addContact();
                    break;

                case 2:
                    book.displayContacts();
                    break;

                case 3:
                    book.editContact();
                    break;

                case 4:
                    book.deleteContact();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}