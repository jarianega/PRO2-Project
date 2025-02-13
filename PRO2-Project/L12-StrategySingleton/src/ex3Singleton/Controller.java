package ex3Singleton;

import java.util.ArrayList;

public class Controller {
    private static final Storage storage = Storage.getInstance();

    public static Person createPerson(String name){
        Person person = new Person(name);
        storage.storePerson(person);
        return person;
    }

    public static ArrayList<Person> getPersons(){
        return storage.getPersons();
    }
}
