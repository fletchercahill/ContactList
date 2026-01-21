import java.util.ArrayList;
import java.util.Scanner;

public class ContactList {
    private ArrayList<Person> contacts;
    // Instantiates array list of contacts
    public ContactList(){
        this.contacts = new ArrayList<>();
    }

    public ArrayList<Person> getContacts() {
        return contacts;
    }
    // Adds contacts
    public void addContact(Person p){
        contacts.add(p);
    }
    // Prints contacts
    public void printContacts(){
        for (Person p: contacts){
            System.out.println(p);
        }
    }
    // Sorts contacts
    public void sort(int sortBy){
        int n = contacts.size();
        if (sortBy == 1){
            // Sort by Person's firstName
            for (int i = 0; i < n - 1; i++){
                for (int j = 0; j < n - 1 - i; j++){
                    if (contacts.get(j).getFirstName().compareTo(contacts.get(j+1).getFirstName()) > 0){
                        Person temp = contacts.get(j);
                        contacts.set(j, contacts.get(j + 1));
                        contacts.set(j + 1, temp);
                    }
                }
            }
        }
        else if (sortBy == 2){
            // Sort by Person's lastName
            for (int i = 0; i < n - 1; i++){
                for (int j = 0; j < n - 1 - i; j++){
                    if (contacts.get(i).getLastName().compareTo(contacts.get(j).getLastName()) < 0){
                        Person temp = contacts.get(j);
                        contacts.set(j, contacts.get(j + 1));
                        contacts.set(j + 1, temp);
                    }
                }
            }
        }
        else{
            for (int i = 0; i < n - 1; i++){
                // Sort by lexigraphical composition of phone number
                for (int j = 0; j < n - 1 - i; j++){
                    if (contacts.get(i).getPhoneNumber().compareTo(contacts.get(j).getPhoneNumber()) < 0){
                        Person temp = contacts.get(j);
                        contacts.set(j, contacts.get(j + 1));
                        contacts.set(j + 1, temp);
                    }
                }
            }
        }
    }
    // Searching by first name
    public Person searchByFirstName(String firstName){
        for (Person p : contacts){
            if (p.getFirstName().equals(firstName)){
                return p;
            }
        }
        return null;
    }
    // Searching by last name
    public Person searchByLastName(String lastName){
        for (Person p : contacts){
            if (p.getLastName().equals(lastName)){
                return p;
            }
        }
        return null;
    }
    // Searching by phone number
    public Person searchByPhoneNumber(String phoneNumber){
        for (Person p : contacts){
            if (p.getPhoneNumber().equals(phoneNumber)){
                return p;
            }
        }
        return null;
    }
    // Loops through all contacts, printing out only the students
    public void listStudents(){
        for (Person p : contacts){
            if (p instanceof Student){
                System.out.println(p);
            }
        }
    }
    // Main loop
    public void run (){
        Scanner scan = new Scanner(System.in);
        int input = -1;
        // Continues to loop until user exits
        while(input != 0){
            System.out.println("Menu:");
            System.out.println("1. Add Contact");
            System.out.println("2. List All Contacts By First Name");
            System.out.println("3. List All Contacts by Last Name");
            System.out.println("4. List All Contacts by Phone Number");
            System.out.println("5. List All Students");
            System.out.println("6. Search By First Name");
            System.out.println("7. Search By Last Name");
            System.out.println("8. Search By Phone Number");
            System.out.println("0. Exit");
            input = scan.nextInt();
            scan.nextLine();
            // Adds a contact
            if (input == 1){
                System.out.println("Select a type of contact to add:");
                System.out.println("1. Student");
                System.out.println("2. Athlete");
                int num = scan.nextInt();
                scan.nextLine();
                // Adds a student
                if (num == 1){
                    System.out.println("Please fill in the following information.");
                    System.out.println("First Name: ");
                    String firstName = scan.nextLine();
                    System.out.println("Last Name: ");
                    String lastName = scan.nextLine();
                    System.out.println("Phone Number: ");
                    String phoneNumber = scan.nextLine();
                    System.out.println("Grade: ");
                    int grade = scan.nextInt();
                    scan.nextLine();
                    Person p = new Student(firstName, lastName, phoneNumber, grade);
                    addContact(p);
                }
                // Adds an athlete
                else{
                    System.out.println("Please fill in the following information.");
                    System.out.println("First Name: ");
                    String firstName = scan.nextLine();
                    System.out.println("Last Name: ");
                    String lastName = scan.nextLine();
                    System.out.println("Phone Number: ");
                    String phoneNumber = scan.nextLine();
                    System.out.println("Sport: ");
                    String sport = scan.nextLine();
                    Person p = new Athlete (firstName, lastName, phoneNumber, sport);
                    addContact(p);
                }
            }
            // Prints out all contacts by order of first name
            else if (input == 2){
                sort(1);
                printContacts();
            }
            // Prints out all contacts by order of last name
            else if (input == 3){
                sort(2);
                printContacts();
            }
            // Prints out all contacts by order of their phone number
            else if (input == 4){
                sort(3);
                printContacts();
            }
            // Prints out all the students
            else if (input == 5){
                listStudents();
            }
            // Searches for person by first name
            else if (input == 6){
                System.out.println("Enter a name:");
                String currentName = scan.nextLine();
                Person result  = searchByFirstName(currentName);
                if (result == null){
                    System.out.println(currentName + " is not in the list.");
                }
                else{
                    System.out.println(result);
                }
            }
            // Searches for person by last name
            else if (input == 7){
                System.out.println("Enter a name:");
                String currentName = scan.nextLine();
                Person result  = searchByLastName(currentName);
                if (result == null){
                    System.out.println(currentName + " is not in the list.");
                }
                else{
                    System.out.println(result);
                }
            }
            // Searches for person by phone number
            else if (input == 8){
                System.out.println("Enter a phone number:");
                String currentPhone = scan.nextLine();
                Person result  = searchByPhoneNumber(currentPhone);
                if (result == null){
                    System.out.println(currentPhone + " is not in the list.");
                }
                else{
                    System.out.println(result);
                }
            }
            // Exits loop
            else{
                input = 0;
            }
        }

    }
    public static void main(String[] args) {
        // Starts the loop
        ContactList c = new ContactList();
        c.run();
    }

}
