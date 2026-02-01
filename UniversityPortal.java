// class MyThread extends Thread {
//     public void run() {
//         for (int i = 1; i <= 5; i++) {
//             System.err.println(Thread.currentThread().getName() + " - count: " + i);
//         }
//     }
// }

// public class ThreadExample {
//     public static void main(String[] args) {

//         MyThread t1 = new MyThread();
//         t1.setName("Thread A");
//         t1.start();
//     }
// }
//

// Thread for Login Task
class LoginTask extends Thread {
    public void run() {
        System.out.println("Login Task Started");
        System.out.println("User Logged In Successfully!");
    }
}

class AttendanceTask extends Thread {
    public void run() {
        System.out.println("Attendance View Task Started");
        System.out.println("Attendance: 90% Present");
    }
}

class FeePaymentTask extends Thread {
    public void run() {
        System.out.println("Fee Payment Task Started");
        System.out.println("Fee Payment Successful!");
    }
}

public class UniversityPortal {
    public static void main(String[] args) {

        System.out.println(" University Online Portal");

        LoginTask login = new LoginTask();
        AttendanceTask attendance = new AttendanceTask();
        FeePaymentTask fee = new FeePaymentTask();

        login.start();        
        attendance.start();   
        fee.start();          
    }
}


import java.util