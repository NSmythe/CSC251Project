public class Policy {

    private int policyNumber;
    private String providerName;
    private Policyholder policyholder;

    public Policy(int policyNumber, String providerName, Policyholder policyholder) {
        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.policyholder = policyholder;
    }

    public int getPolicyNumber() {
        return policyNumber;
    }

    public String getProviderName() {
        return providerName;
    }

    public Policyholder getPolicyholder() {
        return policyholder;
    }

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
