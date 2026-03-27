import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;
    String email;

    Contact(String name, String phone, String email) {
        this.name = name;
        this.phone = phone;
        this.email = email;
    }
}

public class ContactManager {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Contact> contacts = new ArrayList<>();
        int choice;

        do {
            System.out.println("\nContact Management System");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            if (choice == 1) {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Phone Number: ");
                String phone = sc.nextLine();
                System.out.print("Enter Email: ");
                String email = sc.nextLine();
                contacts.add(new Contact(name, phone, email));
                System.out.println("Contact added successfully!");

            } else if (choice == 2) {
                if (contacts.isEmpty()) {
                    System.out.println("No contacts to display.");
                } else {
                    System.out.println("Contact List:");
                    for (int i = 0; i < contacts.size(); i++) {
                        Contact c = contacts.get(i);
                        System.out.println((i + 1) + ". " + c.name + " | " + c.phone + " | " + c.email);
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter the contact number to edit: ");
                int index = sc.nextInt() - 1;
                sc.nextLine();
                if (index >= 0 && index < contacts.size()) {
                    System.out.print("Enter New Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String email = sc.nextLine();
                    contacts.set(index, new Contact(name, phone, email));
                    System.out.println("Contact updated successfully.");
                } else {
                    System.out.println("Invalid contact number.");
                }

            } else if (choice == 4) {
                System.out.print("Enter the contact number to delete: ");
                int index = sc.nextInt() - 1;
                sc.nextLine();
                if (index >= 0 && index < contacts.size()) {
                    contacts.remove(index);
                    System.out.println("Contact deleted successfully.");
                } else {
                    System.out.println("Invalid contact number.");
                }

            } else if (choice == 5) {
                System.out.println("Exiting... Thank you!");
            } else {
                System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}