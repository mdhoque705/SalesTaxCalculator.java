import java.util.HashMap;
import java.util.Scanner;
public class SalesTaxCalculator {
    public static void main(String[] args) {
        HashMap<String, Double> statesandTaxrates = new HashMap<>();

        // Store the names of the states and the tax rates of each state in the Hashmap
        statesandTaxrates.put("alabama", 4.00);
        statesandTaxrates.put("alaska", 0.00);
        statesandTaxrates.put("arizona", 5.60);
        statesandTaxrates.put("arkansas", 6.50);
        statesandTaxrates.put("california", 7.25);
        statesandTaxrates.put("colorado", 2.90);
        statesandTaxrates.put("connecticut", 6.35);
        statesandTaxrates.put("delaware", 0.00);
        statesandTaxrates.put("florida", 6.00);
        statesandTaxrates.put("georgia", 4.00);
        statesandTaxrates.put("hawaii", 4.00);
        statesandTaxrates.put("idaho", 6.00);
        statesandTaxrates.put("illinois", 6.25);
        statesandTaxrates.put("indiana", 7.00);
        statesandTaxrates.put("iowa", 6.00);
        statesandTaxrates.put("kansas", 6.50);
        statesandTaxrates.put("kentucky", 6.00);
        statesandTaxrates.put("louisiana", 4.45);
        statesandTaxrates.put("maine", 5.50);
        statesandTaxrates.put("maryland", 6.00);
        statesandTaxrates.put("massachusetts", 6.25);
        statesandTaxrates.put("michigan", 6.00);
        statesandTaxrates.put("minnesota", 6.875);
        statesandTaxrates.put("mississippi", 7.00);
        statesandTaxrates.put("missouri", 4.225);
        statesandTaxrates.put("montana", 0.00);
        statesandTaxrates.put("nebraska", 5.50);
        statesandTaxrates.put("nevada", 6.85);
        statesandTaxrates.put("new hampshire", 0.00);
        statesandTaxrates.put("new jersey", 6.625);
        statesandTaxrates.put("new mexico", 5.125);
        statesandTaxrates.put("new york", 4.00);
        statesandTaxrates.put("north carolina", 4.75);
        statesandTaxrates.put("north dakota", 5.00);
        statesandTaxrates.put("ohio", 5.75);
        statesandTaxrates.put("oklahoma", 4.50);
        statesandTaxrates.put("oregon", 0.00);
        statesandTaxrates.put("pennsylvania", 6.00);
        statesandTaxrates.put("rhode island", 7.00);
        statesandTaxrates.put("south carolina", 6.00);
        statesandTaxrates.put("south dakota", 4.50);
        statesandTaxrates.put("tennessee", 7.00);
        statesandTaxrates.put("texas", 6.25);
        statesandTaxrates.put("utah", 4.85);
        statesandTaxrates.put("vermont", 6.00);
        statesandTaxrates.put("virginia", 5.30);
        statesandTaxrates.put("washington", 6.50);
        statesandTaxrates.put("west virginia", 6.00);
        statesandTaxrates.put("wisconsin", 5.00);
        statesandTaxrates.put("wyoming", 4.00);
        statesandTaxrates.put("district of columbia", 6.00);

        System.out.println("Welcome to the Sales Tax Calculator");
        Scanner scanner = new Scanner(System.in);
        String state = "";
        while (true) {
            System.out.println("State:");
             state = scanner.nextLine().trim().toLowerCase(); // Assigning user input to state
            if (state.matches("[a-zA-Z ]+"))  // Using Regex so that only letters and spaces can be allowed for the user input
                break;
            else {
                System.out.println("Invalid input. Please enter letters only for the state.");
            }
        }

        float amount;
        while (true) {
            System.out.print("Price: ");
            if (scanner.hasNextFloat()) {
                amount = scanner.nextFloat();  // Checking if the users input is valid
                break;  // If the user's input is valid then break the loop
            } else {
                System.out.println("Invalid input. Please enter a valid number for the price.");
                scanner.next();  // Clear the invalid input
            }
        }

     //Process of getting the Sales Tax Rate from the hashmap and Doing the calcuation
        if(statesandTaxrates.containsKey(state) ) {
            double taxrate = statesandTaxrates.get(state);
            double tax = (taxrate / 100) * amount ;
            System.out.println("The sales tax of your item is $" + tax );
            double Total= tax+ amount;
            System.out.println("The total price of the product is $" + Total );
        } else {
            System.out.println("Your State Does not have any Sales Tax");
            System.out.println("The Total Price of the Product is $" + amount);}
    }}