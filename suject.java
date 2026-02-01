// Parent class (Superclass)
class University {
    void subjectChoice() {
        System.out.println("Every student must choose their own subject.");
    }
}

// Child class (Subclass)
class Student extends University {
    @Override
    void subjectChoice() {
        System.out.println("Student has chosen Mathematics as their subject.");
    }

    public static void main(String[] args) {
        Student s = new Student();

        // Calling the overridden method
        s.subjectChoice();
    }
}
