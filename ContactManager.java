import java.util.ArrayList;
import java.util.Scanner;

class Contact {
    String name;
    String phone;

    Contact(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Phone: " + phone;
    }
}

public class ContactManager {
    public static void main(String[] args) {
        ArrayList<Contact> contacts = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nContact Manager Menu:");
            System.out.println("1. Add Contact");
            System.out.println("2. Show Contacts");
            System.out.println("3. Remove Contact");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consumes the newline

            switch (choice) {
                case 1:
                    System.out.print("Enter the contact name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter the contact phone: ");
                    String phone = scanner.nextLine();
                    contacts.add(new Contact(name, phone));
                    System.out.println("Contact added!");
                    break;
                case 2:
                    if (contacts.isEmpty()) {
                        System.out.println("No contacts yet!");
                    } else {
                        System.out.println("Contacts:");
                        for (int i = 0; i < contacts.size(); i++) {
                            System.out.println((i + 1) + ". " + contacts.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter the contact number to remove: ");
                    int contactNumber = scanner.nextInt();
                    if (contactNumber > 0 && contactNumber <= contacts.size()) {
                        contacts.remove(contactNumber - 1);
                        System.out.println("Contact removed!");
                    } else {
                        System.out.println("Invalid contact number.");
                    }
                    break;
                case 4:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}