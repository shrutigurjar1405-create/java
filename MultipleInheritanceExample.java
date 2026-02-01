// interface 1
interface Printable {
    void print();
}
// interface 2
interface Showable {
    void show();
}
class Demo implements Printable, Showable {
    public void print() {
        System.out.println("Printing message from Printable interface.");
    }

    public void show() {
        System.out.println("Showing message from Showable interface.");
    }
}

public class MultipleInheritanceExample {
    public static void main(String args[]) {
        Demo obj = new Demo();
        obj.print();
        obj.show();
    }
}

