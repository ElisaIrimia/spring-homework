package week_4;
class Student {
    private String name;
    private int id;
    private static int studentCount = 0;

    Student(String name) {
        this.name = name;
        studentCount++;
        this.id = studentCount;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public static int getStudentCount() {
        return studentCount;
    }
}

public class Ex8 {
    public static void main(String[] args) {
        Student s1 = new Student("Maria");
        Student s2 = new Student("Mircea");
        Student s3 = new Student("Mihai");

        System.out.println("Student: " + s1.getName() + ", ID: " + s1.getId());
        System.out.println("Student: " + s2.getName() + ", ID: " + s2.getId());
        System.out.println("Student: " + s3.getName() + ", ID: " + s3.getId());
        System.out.println("Total students: " + Student.getStudentCount());
    }
}