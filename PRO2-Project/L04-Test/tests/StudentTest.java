import static org.junit.jupiter.api.Assertions.*;

import eks.Student;
import eks.TooManyGradesException;

class StudentTest {

    @org.junit.jupiter.api.Test
    void averageGrade() throws TooManyGradesException {
        // Arrange
        Student student = new Student("Jane Jensen", 22);
        student.addGrade(7);
        student.addGrade(12);
        student.addGrade(2);
        // Act
        double actualResult = student.averageGrade();
        // Assert
        assertEquals(7, actualResult, 0.0001);
    }
}