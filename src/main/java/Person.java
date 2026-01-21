public class Person {
    private String firstName;
    private String lastName;
    private String phoneNumber;
    // Parent constructor for person
    public Person (String firstName, String lastName, String phoneNumber){
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
    }
    // Getters for person attributes
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    // Generic person toString
    public String toString(){
        return firstName + " " + lastName + "- #" + phoneNumber;
    }
}
