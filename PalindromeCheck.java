// import java.util.Scanner;

// // Class containing all area methods
// class AreaCalculator {

//     // Area of Circle
//     double areaCircle(double r) {
//         return 3.14 * r * r;
//     }

//     // Area of Square
//     double areaSquare(double s) {
//         return s * s;
//     }

//     // Area of Rectangle
//     double areaRectangle(double l, double b) {
//         return l * b;
//     }

//     // Area of Cone (Surface Area formula)
//     double areaCone(double r, double h) {
//         return 3.14 * r * (r + h);
//     }

//     // Area of Triangle
//     double areaTriangle(double base, double height) {
//         return 0.5 * base * height;
//     }
// }

// // Main class
// public class Main {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);
//         AreaCalculator ac = new AreaCalculator();

//         System.out.println("=== AREA CALCULATOR ===");
//         System.out.println("1. Circle");
//         System.out.println("2. Square");
//         System.out.println("3. Rectangle");
//         System.out.println("4. Cone");
//         System.out.println("5. Triangle");
//         System.out.print("Enter your choice: ");
//         int choice = sc.nextInt();

//         switch (choice) {

//             case 1:
//                 System.out.print("Enter radius: ");
//                 double r = sc.nextDouble();
//                 System.out.println("Area of Circle = " + ac.areaCircle(r));
//                 break;

//             case 2:
//                 System.out.print("Enter side: ");
//                 double s = sc.nextDouble();
//                 System.out.println("Area of Square = " + ac.areaSquare(s));
//                 break;

//             case 3:
//                 System.out.print("Enter length: ");
//                 double l = sc.nextDouble();
//                 System.out.print("Enter breadth: ");
//                 double b = sc.nextDouble();
//                 System.out.println("Area of Rectangle = " + ac.areaRectangle(l, b));
//                 break;

//             case 4:
//                 System.out.print("Enter radius: ");
//                 double cr = sc.nextDouble();
//                 System.out.print("Enter height: ");
//                 double ch = sc.nextDouble();
//                 System.out.println("Area of Cone = " + ac.areaCone(cr, ch));
//                 break;

//             case 5:
//                 System.out.print("Enter base: ");
//                 double base = sc.nextDouble();
//                 System.out.print("Enter height: ");
//                 double height = sc.nextDouble();
//                 System.out.println("Area of Triangle = " + ac.areaTriangle(base, height));
//                 break;

//             default:
//                 System.out.println("Invalid choice! Please enter between 1 - 5.");
//         }
//     }
// }



import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int temp = num;
        int reverse = 0;

        // Reverse the number using while loop
        while (temp > 0) {
            int digit = temp % 10;
            reverse = reverse * 10 + digit;
            temp = temp / 10;
        }

        // Check using if–else
        if (num == reverse) {
            System.out.println(num + " is a Palindrome Number.");
        } else {
            System.out.println(num + " is NOT a Palindrome Number.");
        }
    }
}
