import java.util.ArrayList;
import java.util.Scanner;

public class ContactList {
    private ArrayList<Person> contacts;
    public ContactList(){
        this.contacts = new ArrayList<>();
    }
    public static void main(String[] args) {
        //
    }

    public ArrayList<Person> getContacts() {
        return contacts;
    }
    public void addContact(Person p){
        contacts.add(p);
    }
    public void printContacts(){
        for (Person p: contacts){
            System.out.println(p);
        }
    }
    public void sort(int sortBy){
        int n = contacts.size();
        if (sortBy == 1){
            // Sort by Person's firstName
            for (int i = 0; i < n - 1; i++){
                for (int j = 0; j < n - 1 - i; j++){
                    if (contacts.get(i).getFirstName().compareTo(contacts.get(j).getFirstName()) < 0){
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
    public void listStudents(){
        for (Person p : contacts){
            if (p instanceof Student){
                System.out.println(p);
            }
        }
    }
    public void run (){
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
        Scanner scan = new Scanner(System.in);
        int input = -1;
        while(input != 0){
            input = scan.nextInt();
            scan.nextLine();
            if (input == 1){
                System.out.println("Select a type of contact to add:");
                System.out.println("1. Student");
                System.out.println("2. Athlete");
                int num = scan.nextInt();
                scan.nextLine();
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
                    contacts.add(p);
                }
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
                    contacts.add(p);
                }
            }
            else if (input == 2){
                sort(1);
                listStudents();
            }
            else if (input == 3){
                sort(2);
                listStudents();
            }
            else if (input == 4){
                sort(3);
                listStudents();
            }
            else if (input == 5){
                listStudents();
            }
            else if (input == 6){
                System.out.println("Enter a name:");
                String currentName = scan.nextLine();
                searchByFirstName(currentName);
            }
        }

    }

}
