package testing;
import code.Date;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.text.SimpleDateFormat;
import java.util.Calendar;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)


public class DateTests {

    @Test
    void test_isGoodInput_basic() {
        // Arrange
        String toCheck = "2025 08 08";
        // Act
        boolean test_result = Date.isGoodInputDate(toCheck);
        // Assert
        assertTrue(test_result, "Used <2025 08 08>. Result should have been true.");
    }

    @Test
    void test_isGoodInput_withTime() {
        // Arrange
        String toCheck = "2025/8 8:8-8 p.m.";
        // Act
        boolean test_result = Date.isGoodInputDate(toCheck);
        // Assert
        assertTrue(test_result, "Used <2025/8 8:8-8 p.m.> Result should have been true.");
    }

    @Test
    void test_isGoodInput_wrongValues() {
        // Arrange
        String toCheck = "203/01:01-12 23 3";
        // Act
        boolean test_result = Date.isGoodInputDate(toCheck);
        // Assert
        assertFalse(test_result, "Used <2030/01:01-12 23 3>. Result should have been false.");
    }

    @Test
    void test_isGoodInput_wrongLength() {
        // Arrange
        String toCheck = "9999-12-31-11-";
        // Act
        boolean test_result = Date.isGoodInputDate(toCheck);
        // Assert
        assertFalse(test_result, "Used <#9999-12-31-11-59-2>. Result should have been false.");
    }

    @Test
    void test_isGoodInput_extraCharacters() {
        // Arrange
        String toCheck = "{2030/   01,   01- 12 :23 am     #";
        // Act
        boolean test_result = Date.isGoodInputDate(toCheck);
        // Assert
        assertFalse(test_result, "Used <{2030/   01,   01- 12 :23 am     #>. Result should have been false.");
    }

    @Test
    void test_formatDate_upperEdgeCases() {
        // Arrange
        String toCheck = "9999 12 31";
        // Act
        boolean test_result = Date.formatDate(toCheck).equals("9999-12-31-11-59-1");
        // Assert
        assertTrue(test_result, "Used <9999 12 31>. Result should have been true.");
    }

    @Test
    void test_formatDate_lowerEdgeCases() {
        // Arrange
        String toCheck = "2025 01 01";
        // Act
        boolean test_result = Date.formatDate(toCheck).equals("2025-01-01-11-59-1");
        // Assert
        assertTrue(test_result, "Used <2025 01 01>. Result should have been true.");
    }

    @Test
    void test_formatDate_lowerEdgeWithTime() {
        // Arrange
        String toCheck = "2025 01 01 1 00 am";
        // Act
        boolean test_result = Date.formatDate(toCheck).equals("2025-01-01-1-00-0");
        // Assert
        assertTrue(test_result, "Used <2025 01 01 1 00 am>. Result should have been true.");
    }

    @Test
    void test_formatDate_upperEdgeWithTime() {
        // Arrange
        String toCheck = "9999.12/31 12:36 pm";
        // Act
        boolean test_result = Date.formatDate(toCheck).equals("9999-12-31-12-36-1");
        // Assert
        assertTrue(test_result, "Used <9999.12/31 12:36 pm>. Result should have been true.");
    }

    @Test
    void test_isRealDate_notRealUpper() {
        // Arrange
        String toCheck = "2025 13 31";
        Date testDate = new Date(toCheck);
        // Act
        boolean test_result = testDate.toString().equals("2025-13-31");
        // Assert
        assertFalse(test_result, "Used <2025 13 31>. Result should have been false.");
    }

    @Test
    void test_isRealDate_zeroTime() {
        // Arrange
        String toCheck = "2000 00 00 00 00 am";
        Date testDate = new Date(toCheck);
        // Act
        boolean test_result = testDate.toString().equals("2000-00-00-00-00-a.m.");
        // Assert
        assertFalse(test_result, "Used <2000 00 00 00 00 am>. Result should have been false.");
    }

    @Test
    void test_isRealDate_notLeapYear() {
        // Arrange
        String toCheck = "2025-02-29";
        Date testDate = new Date(toCheck);
        // Act
        boolean test_result = testDate.toString().equals("2025-02-29");
        // Assert
        assertFalse(test_result, "Used <2025-02-29>. Result should have been true.");
    }

    @Test
    void test_isOverdue_notOverdue() {
        // Arrange
        String toCheck = "2024 04 5";
        Date testDate = new Date(toCheck);
        // Act
        boolean test_result = Date.isOverdue(testDate.getCalendarDate());
        // Assert

        assertFalse(test_result, "Used <2024 04 5>. Result should have been false.");
    }

    @Test
    void test_isOverdue_overdueTime() {
        // Arrange
        String toCheck = "2024 04 04 1 00 am";
        Date testDate = new Date(toCheck);
        // Act
        boolean test_result = Date.isOverdue(testDate.getCalendarDate());
        // Assert
        assertTrue(test_result, "Used <2024 04 04 1 00 am>. Result should have been true.");
    }

    @Test
    void test_isOverdue_overdue() {
        // Arrange
        String toCheck = "2024 03 29";
        Date testDate = new Date(toCheck);
        // Act
        boolean test_result = Date.isOverdue(testDate.getCalendarDate());
        // Assert
        assertTrue(test_result, "Used <2024 03 29>. Result should have been true.");
    }

    @Test
    void test_getOutputDate_noTime() {

        // Arrange
        String toCheck = "2025-12-09";
        String expected = "(Tue) Dec 09, 2025";
        Date testDate = new Date(toCheck);
        // Act
        boolean test_result = testDate.toOutputDate().equals(expected);
        // Assert
        assertTrue(test_result, "Used <2025-11-09>. Result should have been true.");
    }
}

