// Creating AgeCalculator class to calculate age
class Sample1 {
    public static void main(String[] args) {

        // Declare and initialize variables
        String name = "Harry";
        int birthYear = 2000;
        int currentYear = 2024;

        // Calculate age
        int age = currentYear - birthYear;

        // Display the result
        System.out.println(name + "'s age in " + currentYear +
                           " is " + age);
    }
}