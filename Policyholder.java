public class Policyholder {

    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus; 
    private double height; 
    private double weight; 

    public Policyholder(String firstName, String lastName, int age,
                        String smokingStatus, double height, double weight) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public String getSmokingStatus() { return smokingStatus; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }

    public double getBMI() {
        return (weight * 703) / (height * height);
    }
}
