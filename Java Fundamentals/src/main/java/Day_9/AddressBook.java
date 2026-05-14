package Day_9;

import java.util.ArrayList;
import java.util.Scanner;

class AddressBook {

    ArrayList<Contact> contacts = new ArrayList<>();

    Scanner sc = new Scanner(System.in);

    // Add Contact
    public void addContact() {

        System.out.println("\nEnter Contact Details");

        System.out.print("First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Address: ");
        String address = sc.nextLine();

        System.out.print("City: ");
        String city = sc.nextLine();

        System.out.print("State: ");
        String state = sc.nextLine();

        System.out.print("Zip: ");
        String zip = sc.nextLine();

        System.out.print("Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Contact person = new Contact(firstName, lastName, address,
                city, state, zip, phone, email);

        contacts.add(person);

        System.out.println("Contact Added Successfully");
    }

    // Display Contacts
    public void displayContacts() {

        if(contacts.isEmpty()) {
            System.out.println("No Contacts Found");
            return;
        }

        for(Contact person : contacts) {
            person.displayContact();
        }
    }

    // Edit Contact
    public void editContact() {

        System.out.print("Enter First Name to Edit: ");
        String name = sc.nextLine();

        for(Contact person : contacts) {

            if(person.firstName.equalsIgnoreCase(name)) {

                System.out.println("Enter New Details");

                System.out.print("New Address: ");
                person.address = sc.nextLine();

                System.out.print("New City: ");
                person.city = sc.nextLine();

                System.out.print("New State: ");
                person.state = sc.nextLine();

                System.out.print("New Zip: ");
                person.zip = sc.nextLine();

                System.out.print("New Phone Number: ");
                person.phoneNumber = sc.nextLine();

                System.out.print("New Email: ");
                person.email = sc.nextLine();

                System.out.println("Contact Updated Successfully");

                return;
            }
        }

        System.out.println("Contact Not Found");
    }

    // Delete Contact
    public void deleteContact() {

        System.out.print("Enter First Name to Delete: ");
        String name = sc.nextLine();

        for(Contact person : contacts) {

            if(person.firstName.equalsIgnoreCase(name)) {

                contacts.remove(person);

                System.out.println("Contact Deleted Successfully");

                return;
            }
        }

        System.out.println("Contact Not Found");
    }
}
