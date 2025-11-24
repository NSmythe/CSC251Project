import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Demo program for Project 2.
 * Reads policy data from PolicyInformation.txt, creates Policy
 * objects, stores them in an ArrayList, displays each policy,
 * and shows the number of smokers and non-smokers.
 */
public class PolicyDemo {

    /**
     * The main method for the demo program.
     *
     * @param args command line arguments (not used)
     * @throws IOException if the file cannot be opened
     */
    public static void main(String[] args) throws IOException {

        // ArrayList can grow to hold any number of policies
        ArrayList<Policy> policies = new ArrayList<Policy>();

        // Open the file
        File file = new File("PolicyInformation.txt");
        Scanner inputFile = new Scanner(file);

        // Read data for each policy (8 values per policy)
        while (inputFile.hasNext()) {
            // Read the policy number (int)
            int policyNumber = inputFile.nextInt();
            inputFile.nextLine(); // clear newline after nextInt

            // Read provider and policyholder names (Strings)
            String providerName = inputFile.nextLine();
            String firstName = inputFile.nextLine();
            String lastName = inputFile.nextLine();

            // Read age (int)
            int age = inputFile.nextInt();
            inputFile.nextLine(); // clear newline after nextInt

            // Read smoking status (String)
            String smokingStatus = inputFile.nextLine();

            // Read height and weight (double)
            double height = inputFile.nextDouble();
            double weight = inputFile.nextDouble();

            // Clear the newline that comes after nextDouble
            if (inputFile.hasNextLine()) {
                inputFile.nextLine();
            }

            // Create Policyholder and Policy objects
            Policyholder holder = new Policyholder(
                    firstName, lastName, age,
                    smokingStatus, height, weight);

            Policy policy = new Policy(policyNumber, providerName, holder);

            // Add Policy to the ArrayList
            policies.add(policy);
        }

        inputFile.close();

        int smokerCount = 0;
        int nonSmokerCount = 0;

        // Display information for each policy
        for (Policy policy : policies) {
            Policyholder h = policy.getPolicyholder();

            System.out.println("Policy Number: " + policy.getPolicyNumber());
            System.out.println("Provider Name: " + policy.getProviderName());
            System.out.println("Policyholder's First Name: " + h.getFirstName());
            System.out.println("Policyholder's Last Name: " + h.getLastName());
            System.out.println("Policyholder's Age: " + h.getAge());
            System.out.println("Policyholder's Smoking Status (smoker/non-smoker): "
                    + h.getSmokingStatus());
            System.out.println("Policyholder's Height: "
                    + h.getHeight() + " inches");
            System.out.println("Policyholder's Weight: "
                    + h.getWeight() + " pounds");
            System.out.printf("Policyholder's BMI: %.2f%n", h.getBMI());
            System.out.printf("Policy Price: $%.2f%n%n",
                    policy.calculatePolicyPrice());

            // Count smokers vs non-smokers
            if (h.getSmokingStatus().equalsIgnoreCase("smoker")) {
                smokerCount++;
            } else {
                nonSmokerCount++;
            }
        }

        // Show totals
        System.out.println("The number of policies with a smoker is: "
                + smokerCount);
        System.out.println("The number of policies with a non-smoker is: "
                + nonSmokerCount);
    }
}
