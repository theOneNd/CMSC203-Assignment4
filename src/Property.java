/*
 * Class: CMSC203 30295
 * Instructor: Professor Grigoriy Grinberg
 * Description: Represents a single rental property with name, city, rent amount, and owner.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Nebiyou Asrat
 */

public class Property {

    private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;

    /**
     * No-arg constructor.
     */
    public Property() {
        this.propertyName = "";
        this.city = "";
        this.rentAmount = 0.0;
        this.owner = "";
    }

    /**
     * Parameter constructor.
     * @param propertyName the name of the property
     * @param city         the city where the property is located
     * @param rentAmount   the monthly rent amount
     * @param owner        the name of the property owner
     */
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
    }

    /**
     * Copy constructor.
     * @param otherProperty the Property object to copy
     */
    public Property(Property otherProperty) {
        this.propertyName = otherProperty.propertyName;
        this.city = otherProperty.city;
        this.rentAmount = otherProperty.rentAmount;
        this.owner = otherProperty.owner;
    }

    /**
     * Returns the property name.
     * @return propertyName
     */
    public String getPropertyName() {
        return propertyName;
    }

    /**
     * Returns the city.
     * @return city
     */
    public String getCity() {
        return city;
    }

    /**
     * Returns the rent amount.
     * @return rentAmount
     */
    public double getRentAmount() {
        return rentAmount;
    }

    /**
     * Returns the owner name.
     * @return owner
     */
    public String getOwner() {
        return owner;
    }

    /**
     * Sets the property name.
     * @param propertyName the new property name
     */
    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    /**
     * Sets the city.
     * @param city the new city
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Sets the rent amount.
     * @param rentAmount the new rent amount
     */
    public void setRentAmount(double rentAmount) {
        this.rentAmount = rentAmount;
    }

    /**
     * Sets the owner name.
     * @param owner the new owner name
     */
    public void setOwner(String owner) {
        this.owner = owner;
    }

    /**
     * Returns a formatted string representation of the property.
     * @return string with property name, city, rent, and owner
     */
    @Override
    public String toString() {
        return "Property Name: " + propertyName
                + ", City: " + city
                + ", Rent: $" + rentAmount
                + ", Owner: " + owner;
    }
}