package testing;

import code.Categories;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)


public class CategoriesTests {

    @Test
    void test_validCustomCat_basic()
    {
        // Arrange
        Categories testCategories = new Categories();
        String toCheck = "Household Chores!";
        // Act
        boolean test_result = testCategories.isValidCustomCat(toCheck);
        // Assert
        assertTrue(test_result, "Used <HouseHold Chores!>. Result should have been true.");
    }
    @Test
    void test_validCustomCat_alreadyExists()
    {
        // Arrange
        Categories testCategories = new Categories();
        String toCheck = "Work";
        // Act
        boolean test_result = testCategories.isValidCustomCat(toCheck);
        // Assert
        assertFalse(test_result, "Used <WoRk>. Result should have been false.");
    }
    @Test
    void test_validCustomCat_containsDelimiter()
    {
        // Arrange
        Categories testCategories = new Categories();
        String toCheck = "Hou@@@sehold Chores!";
        // Act
        boolean test_result = testCategories.isValidCustomCat(toCheck);
        // Assert
        assertFalse(test_result, "Used <Hou@@@sehold Chores!>. Result should have been false.");
    }
    @Test
    void test_validCustomCat_isEmpty()
    {
        // Arrange
        Categories testCategories = new Categories();
        String toCheck = "";
        // Act
        boolean test_result = testCategories.isValidCustomCat(toCheck);
        // Assert
        assertFalse(test_result, "Used empty string. Result should have been false.");
    }
    @Test
    void test_validCustomCat_custom()
    {
        // Arrange
        Categories testCategories = new Categories();
        String toCheck = "custom";
        // Act
        boolean test_result = testCategories.isValidCustomCat(toCheck);
        // Assert
        assertFalse(test_result, "Used <custom>. Result should have been false.");
    }

    @Test
    void test_addCat_withCustom()
    {
        // Arrange
        Categories testCategories = new Categories();
        String toCheck = "Household Chores!";
        testCategories.addCat(toCheck);
        String testString= "[Work, Personal, Household Chores!]";
        // Act
        boolean test_result = testString.equals(testCategories.getAllCategories().toString());
        // Assert
        assertTrue(test_result, "Used <Household Chores!>. Result should have been true.");
    }

}

