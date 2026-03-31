/*
 * Class: CMSC203 30295
 * Instructor: Professor Grigoriy Grinberg
 * Description: Student JUnit 5 test class for the Property class.
 *              Tests default constructor, parameterized constructor,
 *              copy constructor, setters, and toString.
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

public class PropertyJUnitStudentTest {

    private Property property;

    /**
     * Creates a default Property before test.
     */
    @BeforeEach
    public void setUp() {
        property = new Property();
    }

    /**
     * Nullifies the property after test.
     */
    @AfterEach
    public void tearDown() {
        property = null;
    }


    /**
     * Tests that the default constructor initializes all fields to empty/zero.
     */
    @Test
    public void testDefaultConstructor() {
        assertEquals("", property.getPropertyName(), "Default propertyName should be empty string");
        assertEquals("", property.getCity(), "Default city should be empty string");
        assertEquals(0.0, property.getRentAmount(), 0.001, "Default rentAmount should be 0.0");
        assertEquals("", property.getOwner(), "Default owner should be empty string");
    }


    /**
     * Tests that the parameterized constructor correctly stores all field values.
     */
    @Test
    public void testParameterizedConstructor() {
        Property p = new Property("Underworld Apartments", "Rockville", 1200.00, "Enma");
        assertEquals("Underworld Apartments", p.getPropertyName(), "Property name should match");
        assertEquals("Rockville", p.getCity(), "City should match");
        assertEquals(1200.00, p.getRentAmount(), 0.001, "Rent should match");
        assertEquals("Enma", p.getOwner(), "Owner should match");
    }


    /**
     * Tests that the copy constructor creates an independent copy of a Property.
     * Modifying the copy must not affect the original.
     */
    @Test
    public void testCopyConstructor() {
        Property original = new Property("Persian Condos", "Bethesda", 1500.00, "Spenta Maiynu");
        Property copy     = new Property(original);

        // Verify fields were copied correctly
        assertEquals(original.getPropertyName(), copy.getPropertyName(), "Property names should match");
        assertEquals(original.getCity(), copy.getCity(), "Cities should match");
        assertEquals(original.getRentAmount(), copy.getRentAmount(), 0.001, "Rents should match");
        assertEquals(original.getOwner(), copy.getOwner(), "Owners should match");

        // Mutate the copy and confirm the original is unchanged
        copy.setRentAmount(9999.00);
        assertEquals(1500.00, original.getRentAmount(), 0.001, "Original rent should be unchanged after mutating the copy");
    }


    /**
     * Tests that all four setter methods correctly update the fields.
     */
    @Test
    public void testSetters() {
        property.setPropertyName("Vermillion Townhouse");
        property.setCity("Silver Spring");
        property.setRentAmount(950.00);
        property.setOwner("Zhuque");

        assertEquals("Vermillion Townhouse", property.getPropertyName(), "Property name should be updated");
        assertEquals("Silver Spring", property.getCity(), "City should be updated");
        assertEquals(950.00, property.getRentAmount(), 0.001, "Rent should be updated");
        assertEquals("Zhuque", property.getOwner(), "Owner should be updated");
    }


    /**
     * Tests that toString returns a string containing all key field values.
     */
    @Test
    public void testToString() {
        Property p = new Property("Styx Villa", "Gaithersburg", 1100.00, "Hades");
        String result = p.toString();

        assertTrue(result.contains("Styx Villa"), "toString should contain property name");
        assertTrue(result.contains("Gaithersburg"), "toString should contain city");
        assertTrue(result.contains("1100"), "toString should contain rent amount");
        assertTrue(result.contains("Hades"), "toString should contain owner");
    }
}