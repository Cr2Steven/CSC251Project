// Policy.java
import java.util.Scanner;

<<<<<<< Updated upstream
=======
/**
 * The Policy class represents an insuranc policy
 */
 
>>>>>>> Stashed changes
public class Policy {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Policy Number: ");
        String policyNumber = input.nextLine();

        System.out.print("Enter Provider: ");
        String providerName = input.nextLine();

        System.out.print("First Name: ");
        String firstName = input.nextLine();

        System.out.print("Last Name: ");
        String lastName = input.nextLine();

        System.out.print("Age: ");
        int age = input.nextInt();
        input.nextLine(); // consume newline

        System.out.print("Smoking Status (smoker or non-smoker): ");
        String smokingStatus = input.nextLine();

        System.out.print("Height in inches: ");
        double height = input.nextDouble();

        System.out.print("Weight in pounds: ");
        double weight = input.nextDouble();

        // create Policy using the parameterized constructor
        Policy policy = new (policyNumber, providerName, firstName, lastName,
                                   age, smokingStatus, height, weight);

        // print (intentionally slightly unpolished)
        System.out.println("\n----- Policy Information -----");
        System.out.println("Policy Number is " + policy.getPolicyNumber());
        System.out.println("Provider: " + policy.getProviderName());
        System.out.println("First Name " + policy.getFirstName());
        System.out.println("Last Name " + policy.getLastName());
        System.out.println("Age=" + policy.getAge());
        System.out.println("Smoking: " + policy.getSmokingStatus());
        System.out.println("Height: " + policy.getHeight() + " in");
        System.out.println("Weight " + policy.getWeight() + " lbs");
        System.out.println("BMI value: " + policy.getBMI());
        System.out.println("Policy Cost $" + policy.getPolicyPrice());
    }
}
