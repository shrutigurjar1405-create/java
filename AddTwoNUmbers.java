
// class Car{
//     String Brand;
//     String Model;
//     int year;

//     public static void main(String[] args) {
//         Car myCar = new Car();
//         myCar.Brand = "Toyota";
//         myCar.Model = "Corolla";
//         myCar.year = 2022;

//         System.out.println("Brand:" +myCar.Brand);
//         System.out.println("Model:" +myCar.Model);
//         System.out.println("Year:" +myCar.year);

//     }
// }

// public class AddTwoNUmbers{
//     public static int addNumbers(int a,int b){
//         return a + b;
//     }
//     public static void main(String[] args){
//         int num1 = 10;
//         int num2 = 99;
//         int sum = addNumbers(num1 , num2);

//         System.out.println("The sum of two numbers:" + sum);

//     }
// }


// Parent class
class University {
    void subjectChoice() {
        System.out.println("Each student must define their own subject choice.");
    }
}
// Child class
class Student extends University {
    @Override
    void subjectChoice() {
        System.out.println("Student has chosen Computer Science as their subject.");
    }

    // Main method to run the program
    public static void main(String[] args) {
        // Create an object of Student
        Student s1 = new Student();

        // Call the overridden method
        s1.subjectChoice();
    }
}