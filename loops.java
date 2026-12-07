
public class loops {
    public static void main(String[] args) {
        System.out.println("For Loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
        System.out.println("While Loop:");
        int j = 1;

        while (j <= 5) {
            System.out.println(j);
            j++;
        }
        System.out.println("Do While Loop:");
        int k = 1;

        do {
            System.out.println(k);
            k++;
        } while (k <= 5);

        System.out.println("Pattern:");
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.println(i);
        }
        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;
            }
            System.out.println(i);
        }
    }
}


