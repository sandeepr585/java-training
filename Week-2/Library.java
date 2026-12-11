
import java.util.*;

interface Fine {
    void calculateFine(int days);
}

abstract class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    abstract void display();
}

class Student extends Person implements Fine {
    private int id;

    Student(String name) {
        this(name, 101);
    }

    Student(String name, int id) {
        super(name);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    void display() {
        System.out.println("Student: " + name + ", ID: " + id);
    }

    void display(String msg) {
        System.out.println(msg + name);
    }

    @Override
    public void calculateFine(int days) {
        System.out.println("Fine: Rs." + (days * 10));
    }
}

class Book {
    private final int id;
    private final String title;
    private boolean issued;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
        issued = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean status) {
        issued = status;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
        System.out.println("Book added: " + b.getTitle());
    }

    void issueBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && !b.isIssued()) {
                b.setIssued(true);
                System.out.println("Book issued: " + b.getTitle());
                return;
            }
        }
        System.out.println("Book not available!");
    }

    void issueBook(int id, String student) {
        System.out.println("Issued to: " + student);
        issueBook(id);
    }

    void returnBook(int id) {
        for (Book b : books) {
            if (b.getId() == id && b.isIssued()) {
                b.setIssued(false);
                System.out.println("Book returned: " + b.getTitle());
                return;
            }
        }
        System.out.println("Invalid book!");
    }

    void showBooks() {
        for (Book b : books) {
            System.out.println(b.getTitle() + " - " +
                (b.isIssued() ? "Issued" : "Available"));
        }
    }

    public static void main(String[] args) {
        Library l = new Library();

        Student s = new Student("Sandeep", 101);

        Person p = s;
        p.display();

        l.addBook(new Book(1, "Java"));
        l.addBook(new Book(2, "Python"));

        l.showBooks();
        l.issueBook(1, "Sandeep");
        l.showBooks();
        l.returnBook(1);

        s.calculateFine(3);
        s.display("Welcome: ");
    }
}
