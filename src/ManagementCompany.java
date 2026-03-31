/*
 * Class: CMSC203 30295
 * Instructor: Professor Grigoriy Grinberg
 * Description: Represents a management company that owns/manages an array of Property objects.
 *              Supports adding properties, calculating total rent, and deep copying.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Nebiyou Asrat
 */

public class ManagementCompany {

    // maximum number of properties allowed
    public static final int MAX_PROPERTIES = 5;

    private String name;
    private String taxId;
    private Property[] properties;
    private int propertyCount;

    
    /**
     * Parameterized constructor. 
     * @param name  the company name
     * @param taxId the company tax ID
     */
    public ManagementCompany(String name, String taxId) {
        this.name = name;
        this.taxId = taxId;
        this.properties = new Property[MAX_PROPERTIES];
        this.propertyCount = 0;
    }

    /**
     * Copy constructor. 
     * @param otherCompany the ManagementCompany to copy
     */
    public ManagementCompany(ManagementCompany otherCompany) {
        this.name = otherCompany.name;
        this.taxId = otherCompany.taxId;
        this.propertyCount = otherCompany.propertyCount;
        this.properties = new Property[MAX_PROPERTIES];

        // Deep copy each Property using the Property copy constructor
        for (int i = 0; i < propertyCount; i++) {
            this.properties[i] = new Property(otherCompany.properties[i]);
        }
    }


    
    /**
     * Adds a deep copy of a given Property to the properties array.
     * @param p 	the Property to add
     * @return the index where the property was added or -1 if array is full
     */
    public int addProperty(Property p) {
        if (propertyCount >= MAX_PROPERTIES) {
            return -1; // array is full
        }
        properties[propertyCount] = new Property(p);
        propertyCount++;
        return propertyCount - 1;
    }

    
    /**
     * Calculates the total rent of all properties in the array.
     * @return the sum of all property rent amounts
     */
    public double totalRent() {
        double total = 0.0;
        for (int i = 0; i < propertyCount; i++) {
            total += properties[i].getRentAmount();
        }
        return total;
    }

    /**
     * Returns the property stored at a certain index the array.
     * @param index
     * @return property
     */
    public Property getProperty(int index) {
    	return properties[index];
    }
    
    /**
     * Returns the current number of properties stored in the array.
     * @return propertyCount
     */
    public int getPropertyCount() {
        return propertyCount;
    }

    
    /**
     * Returns the company name.
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the company tax ID.
     * @return taxId
     */
    public String getTaxId() {
        return taxId;
    }
    
    
    /**
     * Formats the list of properties in such a way that all is in one place and has 
     * an initial tab applied to each.
     */
    public String getPropertyListAsString() {
    	String result = "";

    	int i = 0;
    	while (properties[i] != null) {
    		result += "\t" + i + ": " + properties[i].toString() + "\n";
    		i++;
    	}
    	
    	return result;
    }

    /**
     * Returns a formatted string that summarizes the company and all its properties,
     * and the total rent.
     * @return formatted summary string
     */
    @Override
    public String toString() {
    	return "Management Company: " + name + 
    			"  (Tax ID: " + taxId + ")\n" +
    			"Properties:\n" + 
    			getPropertyListAsString() + 
    			"Total Rent: $" + totalRent();
    }
}