public class Athlete extends Person{
    // Another subclass of person, unique attribute is sport
    private String sport;
    public Athlete(String firstName, String lastName, String phoneNumber, String sport) {
        super(firstName, lastName, phoneNumber);
        this.sport = sport;
    }

    public String getSport() {
        return sport;
    }
    // Student prints their grade in toString, so Athlete prints their sport
    @Override
    public String toString(){
        return super.toString() + " Sport: " + sport;
    }
}
