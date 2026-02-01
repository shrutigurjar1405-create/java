public class NumberPattern {
    public static void main(String[] args) {

        for(int i = 5; i >= 1; i--) {        // outer loop (numbers 5 to 1)

            for(int j = 1; j <= i; j++) {   // inner loop (repeat number i)
                System.out.print(i);
            }

            System.out.println(); // move to next line
        }
    }
}

