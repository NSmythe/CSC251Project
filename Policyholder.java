public class Policyholder {

    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;     // "smoker" or "non-smoker"
    private double heightInInches;
    private double weightInPounds;

    // ----- CONSTRUCTORS -----

    public Policyholder() {
        this("", "", 0, "non-smoker", 0.0, 0.0);
    }

    public Policyholder(String firstName,
                        String lastName,
                        int age,
                        String smokingStatus,
                        double heightInInches,
                        double weightInPounds) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.heightInInches = heightInInches;
        this.weightInPounds = weightInPounds;
    }

    // ----- GETTERS -----

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public int getAge() {
        return age;
    }

    public String getSmokingStatus() {
        return smokingStatus;
    }

    public double getHeightInInches() {
        return heightInInches;
    }

    public double getWeightInPounds() {
        return weightInPounds;
    }

    // ----- BMI -----

    public double getBMI() {
        if (heightInInches == 0) {
            return 0.0;
        }
        return (weightInPounds * 703)
                / (heightInInches * heightInInches);
    }

    // ----- toString -----

    @Override
    public String toString() {
        return String.format(
                "Policyholder's First Name: %s%n" +
                "Policyholder's Last Name: %s%n" +
                "Policyholder's Age: %d%n" +
                "Policyholder's Smoking Status (Y/N): %s%n" +
                "Policyholder's Height: %.1f inches%n" +
                "Policyholder's Weight: %.1f pounds%n" +
                "Policyholder's BMI: %.2f%n",
                firstName,
                lastName,
                age,
                smokingStatus,
                heightInInches,
                weightInPounds,
                getBMI());
    }
}
