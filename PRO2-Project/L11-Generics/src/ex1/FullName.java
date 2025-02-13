package ex1;

public class FullName implements Comparable<FullName> {
    private String firstName;
    private String lastName;

    public FullName(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return firstName + " " + lastName;
    }

    @Override
    public int compareTo(FullName o) {
        if(lastName == o.lastName){
            return firstName.compareTo(o.firstName);
        }
        return lastName.compareTo(o.lastName);
    }
}
