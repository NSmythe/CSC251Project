import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class PolicyDemo {

    public static void main(String[] args) throws IOException {

        ArrayList<Policy> policies = new ArrayList<>();

        File file = new File("PolicyInformation.txt");
        Scanner inputFile = new Scanner(file);

        while (inputFile.hasNext()) {

            int policyNumber = inputFile.nextInt();
            inputFile.nextLine();  // consume leftover newline

            String providerName = inputFile.nextLine();
            String firstName = inputFile.nextLine();
            String lastName = inputFile.nextLine();

            int age = inputFile.nextInt();
            inputFile.nextLine();  // consume newline after age

            String smokingStatus = inputFile.nextLine();
            double height = inputFile.nextDouble();
            double weight = inputFile.nextDouble();

            // consume the rest of the line if there is one
            if (inputFile.hasNextLine()) {
                inputFile.nextLine();
            }

            // Create Policyholder and Policy objects
            Policyholder holder = new Policyholder(
                    firstName, lastName, age,
                    smokingStatus, height, weight);

            Policy policy = new Policy(policyNumber, providerName, holder);

            policies.add(policy);
        }

        inputFile.close();

        int smokerCount = 0;
        int nonSmokerCount = 0;

        // Display all policies and count smokers/non-smokers
        for (Policy policy : policies) {

            // Implicitly calls Policy.toString()
            System.out.println(policy);
            System.out.println();   // blank line between policies

            String status = policy.getPolicyholder().getSmokingStatus();
            if (status.equalsIgnoreCase("smoker")) {
                smokerCount++;
            } else if (status.equalsIgnoreCase("non-smoker")) {
                nonSmokerCount++;
            }
        }

        // Summary info
        System.out.println("There were " + Policy.getPolicyCount() + " Policy objects created.");
        System.out.println("The number of policies with a smoker is: " + smokerCount);
        System.out.println("The number of policies with a non-smoker is: " + nonSmokerCount);
    }
}
