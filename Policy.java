public class Policy {

    private int policyNumber;
    private String providerName;
    private Policyholder policyholder;

    // static field to track how many Policy objects are created
    private static int policyCount = 0;

    public Policy(int policyNumber, String providerName, Policyholder policyholder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.policyholder = policyholder;
        policyCount++;
    }

    // ----- GETTERS -----
    public int getPolicyNumber() {
        return policyNumber;
    }

    public String getProviderName() {
        return providerName;
    }

    public Policyholder getPolicyholder() {
        return policyholder;
    }

    // ----- PRICE -----
    public double getPolicyPrice() {

        double basePrice = 600.0;
        double additionalFeeAge = 0.0;
        double additionalFeeSmoker = 0.0;

        if (policyholder.getAge() > 50) {
            additionalFeeAge = 75.0;
        }

        if (policyholder.getSmokingStatus().equalsIgnoreCase("smoker")) {
            additionalFeeSmoker = 100.0;
        }

        return basePrice + additionalFeeAge + additionalFeeSmoker;
    }

    // ----- STATIC COUNT -----
    public static int getPolicyCount() {
        return policyCount;
    }

    // ----- toString -----
    @Override
    public String toString() {
        return String.format(
                "Policy Number: %d%n" +
                "Provider Name: %s%n%s" +
                "Policy Price: $%.2f%n",
                policyNumber,
                providerName,
                policyholder.toString(),
                getPolicyPrice()
        );
    }
}
