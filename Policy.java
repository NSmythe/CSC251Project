/**
 * This class represents an insurance policy.
 * It stores the policy number, provider, and the associated policyholder.
 * It can also calculate the policy price.
 */
public class Policy {

    private int policyNumber;
    private String providerName;
    private Policyholder policyholder;

    /**
     * Constructs a Policy object.
     *
     * @param policyNumber the policy number
     * @param providerName the provider name
     * @param policyholder the policyholder object
     */
    public Policy(int policyNumber, String providerName, Policyholder policyholder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.policyholder = policyholder;
    }

    /**
     * Gets the policy number.
     * @return the policy number
     */
    public int getPolicyNumber() {
        return policyNumber;
    }

    /**
     * Gets the provider name.
     * @return the provider name
     */
    public String getProviderName() {
        return providerName;
    }

    /**
     * Gets the policyholder.
     * @return the policyholder object
     */
    public Policyholder getPolicyholder() {
        return policyholder;
    }

    /**
     * Calculates and returns the policy price.
     *
     * Price rules:
     * Base price = $600  
     * Add $75 if age > 50  
     * Add $100 if smoker  
     * Add $20 for each BMI point over 35  
     *
     * @return the calculated policy price
     */
    public double calculatePolicyPrice() {

        double basePrice = 600.0;
        double ageFee = 75.0;
        double smokerFee = 100.0;
        double bmiFee = 20.0;

        double price = basePrice;

        if (policyholder.getAge() > 50) {
            price += ageFee;
        }

        if (policyholder.getSmokingStatus().equalsIgnoreCase("smoker")) {
            price += smokerFee;
        }

        if (policyholder.getBMI() > 35) {
            price += (policyholder.getBMI() - 35) * bmiFee;
        }

        return price;
    }
}
