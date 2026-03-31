/*
 * Class: CMSC203 30295
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit 5 test class for the ManagementCompany class.
 *              Tests addProperty (return value and full-array behavior),
 *              totalRent, getPropertyCount, and the deep-copy constructor.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Nebiyou Asrat
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ManagementCompanyJUnitStudentTest {

    private ManagementCompany company;

    /**
     * Creates a fresh ManagementCompany before test.
     */
    @BeforeEach
    public void setUp() {
        company = new ManagementCompany("Test Corp", "TAX-001");
    }

    /**
     * Nullifies the company after test.
     */
    @AfterEach
    public void tearDown() {
        company = null;
    }


    /**
     * Tests that addProperty returns 0 for the first property added,
     * and increments correctly for subsequent additions.
     */
    @Test
    public void testAddPropertyReturnsIndex() {
        Property p1 = new Property("Apt A", "City 1", 800.00, "Owner 1");
        Property p2 = new Property("Apt B", "City 2", 900.00, "Owner 2");

        int index1 = company.addProperty(p1);
        int index2 = company.addProperty(p2);

        assertEquals(0, index1, "First property should be at index 0");
        assertEquals(1, index2, "Second property should be at index 1");
    }


    /**
     * Tests that addProperty returns -1 when the array is already at MAX_PROPERTY.
     */
    @Test
    public void testAddPropertyWhenFull() {
        // To fill the array to its maximum capacity
        for (int i = 1; i <= ManagementCompany.MAX_PROPERTIES; i++) {
            company.addProperty(new Property("Prop " + i, "City", 500.00, "Owner"));
        }

        // attempt to add one more property beyond the limit
        int result = company.addProperty(new Property("Extra", "City", 600.00, "Owner"));

        assertEquals(-1, result, "addProperty should return -1 when array is full");
    }


    /**
     * Tests that totalRent correctly sums all property rent amounts.
     */
    @Test
    public void testTotalRent() {
        company.addProperty(new Property("A", "C1", 1000.00, "O1"));
        company.addProperty(new Property("B", "C2",  500.00, "O2"));
        company.addProperty(new Property("C", "C3",  750.00, "O3"));

        assertEquals(2250.00, company.totalRent(), 0.001, "Total rent should be 2250.00");
    }


    /**
     * Tests that getPropertyCount starts at 0 and increments with each addition.
     */
    @Test
    public void testGetPropertyCount() {
        assertEquals(0, company.getPropertyCount(), "Initial count should be 0");

        company.addProperty(new Property("Property X", "City 1", 700.00, "O"));
        assertEquals(1, company.getPropertyCount(), "Count should be 1 after one addition");

        company.addProperty(new Property("Property Y", "City 1", 800.00, "O"));
        assertEquals(2, company.getPropertyCount(), "Count should be 2 after two additions");
    }


    /**
     * Tests that the ManagementCompany copy constructor produces an independent deep copy.
     * Adding a property to the original after copying must not affect the copy.
     */
    @Test
    public void testCopyConstructorDeepCopy() {
        company.addProperty(new Property("Origin", "City", 1000.00, "Owner"));

        ManagementCompany companyCopy = new ManagementCompany(company);

        // verify initial counts and total rent match
        assertEquals(company.getPropertyCount(), companyCopy.getPropertyCount(), "Copy should have the same property count as original");
        assertEquals(company.totalRent(), companyCopy.totalRent(), 0.001, "Copy should have the same total rent as original");

        // add another property to the ORIGINAL only
        company.addProperty(new Property("New", "City", 9999.00, "O"));

        assertEquals(1, companyCopy.getPropertyCount(), "Copy count should still be 1 after adding to original");
    }
}