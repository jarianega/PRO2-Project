package ex1;

import java.time.LocalDate;

import static java.time.temporal.ChronoUnit.DAYS;

public class Library {
    /*
Returns the amount of the fine according to the table above.
Pre: calculatedDate < actualDate
     (calculatedDate is the expected return date and
      actualDate is the day you actually return the book)
*/
    public int calculateFine(
            LocalDate calculatedDate,
            LocalDate actualDate,
            boolean adult) {
        int daysExceeded = (int) DAYS.between(calculatedDate, actualDate);

        if (daysExceeded == 0) {
            throw new RuntimeException("Error");
        }

        if (daysExceeded <= 7) {
            return adult ? 20 : 10;
        }

        if (daysExceeded <= 14) {
            return adult ? 60 : 30;
        }
        return adult ? 90 : 45;
    }
}
