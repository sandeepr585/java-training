
public class Main {
    static void add() {
        System.out.println("Sum: " + (10 + 20));
    }
    static void evenOdd() {
        int n = 5;
        System.out.println(n % 2 == 0 ? "Even" : "Odd");
    }
    static void largest() {
        System.out.println(Math.max(10, Math.max(20, 30)));
    }
    static void leapYear() {
        int y = 2024;
        System.out.println(y % 400 == 0 ||
            (y % 4 == 0 && y % 100 != 0) ? "Leap Year" : "Not Leap Year");
    }
    static void table() {
        for (int i = 1; i <= 10; i++)
            System.out.println(5 * i);
    }
    static void factorial() {
        int f = 1;
        for (int i = 1; i <= 5; i++) f *= i;
        System.out.println("Factorial: " + f);
    }
    static void prime() {
        int n = 7, count = 0;
        for (int i = 1; i <= n; i++)
            if (n % i == 0) count++;
        System.out.println(count == 2 ? "Prime" : "Not Prime");
    }
    static void reverse() {
        int n = 123, r = 0;
        while (n > 0) {
            r = r * 10 + n % 10;
            n /= 10;
        }
        System.out.println("Reverse: " + r);
    }
    static void array() {
        int[] a = {10, 20, 5, 30};
        int max = a[0], min = a[0];
        for (int x : a) {
            max = Math.max(max, x);
            min = Math.min(min, x);
        }
        System.out.println("Max: " + max + " Min: " + min);
    }
    static void arraySum() {
        int[] a = {10, 20, 30};
        int sum = 0;
        for (int x : a) sum += x;
        System.out.println("Array Sum: " + sum);
    }

    public static void main(String[] args) {
        add();
        evenOdd();
        largest();
        leapYear();
        table();
        factorial();
        prime();
        reverse();
        array();
        arraySum();
    }
}
