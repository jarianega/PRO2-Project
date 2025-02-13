package ex1;

import java.util.ArrayList;
import java.util.Collections;

public class App {
    public static void main(String[] args) {
        Person<String> personString1 = new Person<>("navn1", 10);
        Person<String> personString2 = new Person<>("navn2", 20);
        System.out.println(personString1);

        Person<FullName> personFullName1 = new Person<>(new FullName("fornavn1", "efternavn1"), 30);
        Person<FullName> personFullName2 = new Person<>(new FullName("fornavn2", "efternavn2"), 40);
        Person<FullName> personFullName3 = new Person<>(new FullName("fornavn0", "efternavn0"), 50);
        Person<FullName> personFullName4 = new Person<>(new FullName("fornavn1", "efternavn2"), 60);
        System.out.println(personFullName1);

        System.out.println(personString1.compareTo(personString2));
        System.out.println(personFullName1.compareTo(personFullName2));

        ArrayList<Person<FullName>> personsFullName = new ArrayList<>();
        personsFullName.add(personFullName1);
        personsFullName.add(personFullName2);
        personsFullName.add(personFullName3);
        personsFullName.add(personFullName4);
        System.out.println(personsFullName);
        Collections.sort(personsFullName);
        System.out.println(personsFullName);

        personsFullName.sort((p1, p2) -> p1.compareTo(p2));
        System.out.println(personsFullName);
        personsFullName.sort((p1, p2) -> p1.getAge() - p2.getAge());
        System.out.println(personsFullName);
    }
}
