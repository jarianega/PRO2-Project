package ex2ex3;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        College college = new College("college name");

        Student student1 = new Student(1, "name2", List.of(7, 10, 12));
        Student student2 = new Student(2, "name1", List.of(7, 10, 12));

        college.addStudent(student1);
        college.addStudent(student2);
        college.addStudent(new Student(3, "name3", List.of(7, 10, 12)));

        System.out.println(college);

        System.out.println(college.calcAverage());

        System.out.println(college.findStudent(2));

        StudentComparator comparator = new StudentComparator();

        System.out.println(comparator.compare(student1, student2));

        System.out.println(student1.compareTo(student2));
    }
}
