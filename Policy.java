// Policy.java
import java.util.Scanner;

/**
 * The Policy class represents an insurance policy
 */
 
public class Policy {

    // Instance variables for policyholder information
    private String policyNumber;
    private String providerName;
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;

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
        Policy policy = new Policy(policyNumber, providerName, firstName, lastName,
                                   age, smokingStatus, height, weight);

  
        System.out.println("\n----- Policy Information -----");
        System.out.println("Policy Number is " + policy.getPolicyNumber());
        System.out.println("Provider: " + providerName);
        System.out.println("First Name " + firstName);
        System.out.println("Last Name " + lastName);
        System.out.println("Age=" + age);
        System.out.println("Smoking: " + smokingStatus);
        System.out.println("Height: " + height + " in");
        System.out.println("Weight " + weight + " lbs");
        System.out.println("BMI value: " + policy.getBMI());
        System.out.println("Policy Cost $" + policy.getPolicyPrice());
    }

    /**
     * Constructs a Policy object with the specified attributes.
     *
     * @param policyNumber The policy number.
     * @param providerName The provider name.
     * @param firstName The policyholder's first name.
     * @param lastName The policyholder's last name.
     * @param age The policyholder's age.
     * @param smokingStatus The smoking status ("smoker" or "non-smoker").
     * @param height The policyholder's height in inches.
     * @param weight The policyholder's weight in pounds.
     */
    public Policy(String policyNumber, String providerName, String firstName, String lastName,
                  int age, String smokingStatus, double height, double weight) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    /**
     * Returns the policy number.
     *
     * @return The policy number.
     */
    public String getPolicyNumber() {
        return policyNumber;
    }

    /**
     * Calculates and returns the Body Mass Index (BMI).
     * <p>
     * Formula: BMI = (weight * 703) / (height * height)
     *
     * @return The BMI value.
     */
    public double getBMI() {
        return (weight * 703) / (height * height);
    }

    /**
     * Calculates and returns the total policy price.
     * <p>
     * Base fee: $600<br>
     * Add $75 if age > 50<br>
     * Add $100 if smoker<br>
     * Add $20 for each BMI point over 35.
     *
     * @return The total policy cost.
     */
    public double getPolicyPrice() {
        double baseFee = 600.0;
        if (age > 50) {
            baseFee += 75.0;
        }
        if (smokingStatus.equalsIgnoreCase("smoker")) {
            baseFee += 100.0;
        }
        double bmi = getBMI();
        if (bmi > 35) {
            baseFee += (bmi - 35) * 20;
        }
        return baseFee;
    }
}
