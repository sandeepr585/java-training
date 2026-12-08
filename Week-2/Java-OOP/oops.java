
interface Fine {
    void calculateFine();
}

abstract class Person {
    String name;
    Person(String name) {
        this.name = name;
    }
    abstract void display();
}

class Student extends Person implements Fine {
    private int bookId;

    Student(String name, int id) {
        super(name);
        bookId = id;
    }

    Student(String name) {
        this(name, 101);
    }

    public void setBookId(int id) {
        bookId = id;
    }

    public int getBookId() {
        return bookId;
    }

    void display() {
        System.out.println(name + " " + bookId);
    }

    void display(String msg) {
        System.out.println(msg + " " + name);
    }

    public void calculateFine() {
        System.out.println("Fine: Rs. 10");
    }
}

public class oops {
    public static void main(String[] args) {
        Student s = new Student("Sandeep");
        s.display();
        s.display("Student:");
        s.setBookId(102);
        System.out.println(s.getBookId());
        s.calculateFine();

        Person p = new Student("Rahul");
        p.display();
    }
}
