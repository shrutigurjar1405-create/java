import java.util.ArrayList;
import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<>();
        System.out.println("Enter marks of first 5 students:");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter mark of student " + i + ": ");
            marks.add(sc.nextInt());
        }
        System.out.println("\nEnter marks of next 5 students:");
        for (int i = 6; i <= 10; i++) {
            System.out.print("Enter mark of student " + i + ": ");
            marks.add(sc.nextInt());
        }
        System.out.println("\nMarks of all 10 students:");
        for (int i = 0; i < marks.size(); i++) {
            System.out.println("Student " + (i + 1) + ": " + marks.get(i));
        }

        sc.close();
    }
}
