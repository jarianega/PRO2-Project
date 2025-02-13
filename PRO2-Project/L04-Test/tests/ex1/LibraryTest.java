package ex1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LibraryTest {
    Library library;


    @BeforeEach
    void setUp(){
        library = new Library();
    }

    @Test
    void calculateFine_zeroDaysExceeded_throwsException() {
        // Arrange
        LocalDate calculatedDate = LocalDate.of(2022, 2, 10);
        LocalDate actualDate = LocalDate.of(2022, 2, 10);
        boolean isAdult = true;

        // Act
        Exception exception = assertThrows(RuntimeException.class, () -> library.calculateFine(calculatedDate, actualDate, isAdult));

        // Assert
        assertEquals("Error",exception.getMessage());
    }

    @Test
    void calculateFine_eightDaysExceeded_returnsSixty() {
        // Arrange
        LocalDate calculatedDate = LocalDate.of(2022, 2, 10);
        LocalDate actualDate = LocalDate.of(2022, 2, 18);
        boolean isAdult = true;

        // Act
        int actualResult = library.calculateFine(calculatedDate, actualDate, isAdult);

        // Assert
        assertEquals(60,actualResult);
    }
}