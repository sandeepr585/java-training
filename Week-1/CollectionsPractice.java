
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CollectionsPractice {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Sandeep");
        names.add("Rahul");
        names.add("Amit");
        names.add("Rahul");   System.out.println("ArrayList: " + names);

        names.remove("Amit");
        System.out.println("After removal: " + names);
        HashSet<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10);

        System.out.println("HashSet: " + numbers);
        HashMap<Integer, String> students = new HashMap<>();
        students.put(101, "Sandeep");
        students.put(102, "Rahul");
        students.put(103, "Amit"); System.out.println("HashMap: " + students);

        System.out.println("Student 101: " +
                           students.get(101));

        for (Integer key : students.keySet()) {
            System.out.println(key + " : " + students.get(key));
        }
    }
}
