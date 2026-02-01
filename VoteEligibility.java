class InvalidAgeException extends Exception {
    InvalidAgeException(String message) {
        super(message);
    }
}
public class VoteEligibility {
    static void validate(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("You are not eligible to vote. Age must be 18 or above.");
        } else {
            System.out.println("You are eligible to vote!");
        }
    }
    public static void main(String[] args) {
        try {
            // Test case 1: Age below 18
            validate(16);
        } 
        catch (InvalidAgeException e) {
            // Handle the custom exception
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues normally...");
    }
}
