package ex2ex3;

import java.util.ArrayList;
import java.util.List;

public class Student implements Comparable<Student> {
    public int studentNo;
    public String name;
    public List<Integer> grades = new ArrayList<>();
    College college;

    public Student(int studentNo, String name, List<Integer> grades) {
        this.studentNo = studentNo;
        this.name = name;
        this.grades = grades;
    }

    public int getStudentNo() {
        return studentNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addGrade(int grade){
        grades.add(grade);
    }

    public List<Integer> getGrades() {
        return grades;
    }

    public College getCollege() {
        return college;
    }

    public String toString(){
        return studentNo + " " + name + "\nGrades: " + grades;
    }

    @Override
    public int compareTo(Student o) {
        return Integer.compare(studentNo, o.studentNo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return studentNo == student.studentNo;
    }

    @Override
    public int hashCode() {
        return studentNo;
    }
}
