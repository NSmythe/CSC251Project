public class PolicyHolder {
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double heightInInches;
    private double weightInPounds;

    public PolicyHolder() {
        this("", "", 0, "non-smoker", 0.0, 0.0);
    }

    public PolicyHolder(String firstName, String lastName, int age,
                        String smokingStatus, double heightInInches, double weightInPounds) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.heightInInches = heightInInches;
        this.weightInPounds = weightInPounds;
    }

    public double getBMI() {
        return (weightInPounds * 703) / (heightInInches * heightInInches);
    }

    @Override
    public String toString() {
        return String.format(
                "Policyholder's First Name: %s%nPolicyholder's Last Name: %s%nPolicyholder's Age: %d%nPolicyholder's Smoking Status (Y/N): %s%nPolicyholder's Height: %.1f inches%nPolicyholder's Weight: %.1f pounds%nPolicyholder's BMI: %.2f%n",
                firstName, lastName, age, smokingStatus, heightInInches, weightInPounds, getBMI());
    }
}
