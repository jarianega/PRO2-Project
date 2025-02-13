package ex3Singleton;

import java.util.ArrayList;

public class Storage {
    private static Storage uniqueInstance;
    private final ArrayList<Person> persons = new ArrayList<>();

    private Storage(){}

    public static Storage getInstance(){
        if(uniqueInstance == null){
            uniqueInstance = new Storage();
        }
        return uniqueInstance;
    }

    public void storePerson(Person person){
        persons.add(person);
    }

    public ArrayList<Person> getPersons() {
        return new ArrayList<>(persons);
    }
}
