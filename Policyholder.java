/**
 * This class represents a policyholder and stores information
 * such as name, age, smoking status, height, and weight.
 */
public class Policyholder {

    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus; 
    private double height; 
    private double weight; 

    /**
     * Constructs a Policyholder object.
     *
     * @param firstName the first name of the policyholder
     * @param lastName the last name of the policyholder
     * @param age the age of the policyholder
     * @param smokingStatus the smoking status ("smoker" or "non-smoker")
     * @param height the height in inches
     * @param weight the weight in pounds
     */
    public Policyholder(String firstName, String lastName, int age,
                        String smokingStatus, double height, double weight) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    /**
     * Gets the policyholder's first name.
     * @return the first name
     */
    public String getFirstName() { return firstName; }

    /**
     * Gets the policyholder's last name.
     * @return the last name
     */
    public String getLastName() { return lastName; }

    /**
     * Gets the age of the policyholder.
     * @return the age
     */
    public int getAge() { return age; }

    /**
     * Gets the smoking status.
     * @return "smoker" or "non-smoker"
     */
    public String getSmokingStatus() { return smokingStatus; }

    /**
     * Gets the height in inches.
     * @return the height
     */
    public double getHeight() { return height; }

    /**
     * Gets the weight in pounds.
     * @return the weight
     */
    public double getWeight() { return weight; }

    /**
     * Calculates the BMI of the policyholder.
     * @return BMI value
     */
    public double getBMI() {
        return (weight * 703) / (height * height);
    }
}
