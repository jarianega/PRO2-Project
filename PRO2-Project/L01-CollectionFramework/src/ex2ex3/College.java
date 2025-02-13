package ex2ex3;

import java.util.*;

public class College {
    public String name;
    public Map<Integer, Student> students = new LinkedHashMap<>();

    public College(String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addStudent(Student student){
        students.put(student.studentNo, student);
        student.college = this;
    }

    public void removeStudent(Student student){
        students.remove(student.studentNo);
        student.college = null;
    }

    public double calcAverage(){
        double gradeSum = 0;
        int count = 0;

        for (Student s : students.values()){
            for(int grade : s.grades){
                gradeSum += grade;
                count++;
            }
        }

        return gradeSum / count;
    }

    public Student findStudent(int studentNo){
        if(students.containsKey(studentNo)){
            return students.get(studentNo);
        }
        return null;
    }

    public String toString(){
        return "College: " + name + "\nStudents: " + students;
    }
}
