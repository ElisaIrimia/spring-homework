import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

    public class StudentGrades {
        public static void main(String[] args) {

            List<Integer> grades = new ArrayList<>();

            grades.add(8);
            grades.add(4);
            grades.add(5);
            grades.add(10);
            grades.add(7);

            System.out.println("Al treilea: " + grades.get(2));
            grades.set(1, 100);

            System.out.println("Contine 10? " + grades.contains(10));

            Set<Integer> unique = new LinkedHashSet<>(grades);
            grades.clear();
            grades.addAll(unique);

            System.out.println(grades);
        }
    }
