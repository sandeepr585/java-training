import java.util.Scanner;

public class basic {
    public static void main(String[] args) {
        int age = 22;
        float percentage = 85.5f;
        double salary = 25000.50;
        char grade = 'A';
        boolean isPassed = true;
        String name = "Sandeep";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Percentage: " + percentage);
        System.out.println("Salary: " + salary);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + isPassed);

        final double PI = 3.14159;
        System.out.println("PI: " + PI);



        int a = 20;
        int b = 10;

        
        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));
        System.out.println("Modulus: " + (a % b));
        System.out.println("a > b: " + (a > b));
        System.out.println("a == b: " + (a == b));
        System.out.println("Logical AND: " + (a > 5 && b > 5));
        System.out.println("Logical OR: " + (a > 25 || b > 5));
        System.out.println("Logical NOT: " + !(a > b));

        a += 5;
        System.out.println("After += 5: " + a);
        a++;
        System.out.println("Increment: " + a);
        a--;
        System.out.println("Decrement: " + a);

        int numb = 100;
        double value = numb;

        System.out.println("Integer: " + numb);
        System.out.println("Double: " + value);

        double price = 99.99;
        int newPrice = (int) price;
        System.out.println("Original price: " + price);
        System.out.println("Converted price: " + newPrice);
        String number = "123";
        int result = Integer.parseInt(number);
        System.out.println("String to integer: " + result);
    

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("Odd number");
        }
        if (num > 0) {
            System.out.println("Positive number");
        } else if (num < 0) {
            System.out.println("Negative number");
        } else {
            System.out.println("Zero");
        }
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
        }

        sc.close();
    }
}



