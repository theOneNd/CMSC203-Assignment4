/*
 * Class: CMSC203 30295
 * Instructor: Professor Grigoriy Grinberg
 * Description: Console driver for the Property Management Application.
 *              Demonstrates creating a ManagementCompany, adding Property objects,
 *              using copy constructors, and printing company information.
 * Due: 03/30/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Nebiyou Asrat
 */

public class PropertyDriver {

    public static void main(String[] args) {

        ManagementCompany company = new ManagementCompany("Sunrise Realty", "TAX-9001");

        Property p1 = new Property("Underworld Apartments", "Rockville", 1200.00, "Enma");
        Property p2 = new Property("Persia Condos", "Bethesda", 1500.00, "Spenta Maiynu");
        Property p3 = new Property("Vermillion Townhouse", "Silver Spring", 950.00, "Zhuque");
        // p4 made using the 'deep copy' constructor
        Property p4 = new Property(p1);
        p4.setRentAmount(1300.00);
        p4.setPropertyName("Inferno Apartments - Unit B");
        
        

        System.out.println("Original p1 rent after modifying copy: $" + p1.getRentAmount());
        System.out.println("Copy p4 rent: $" + p4.getRentAmount());
        System.out.println();


        int index1 = company.addProperty(p1);
        System.out.println("Added p1 at index: " + index1);
        int index2 = company.addProperty(p2);
        System.out.println("Added p2 at index: " + index2);
        int index3 = company.addProperty(p3);
        System.out.println("Added p3 at index: " + index3);
        int index4 = company.addProperty(p4);
        System.out.println("Added p4 at index: " + index4);

        System.out.println();


        System.out.println("===== Company Summary =====");
        System.out.println(company.toString());
        System.out.println();

        // To demonstrate deep copy of ManagementCompany
        ManagementCompany companyCopy = new ManagementCompany(company);
        System.out.println("===== Copied Company Summary =====");
        System.out.println(companyCopy.toString());
        System.out.println();

    }
}