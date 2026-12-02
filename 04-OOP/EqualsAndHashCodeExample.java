
import java.util.Objects;

public class EqualsAndHashCodeExample {

    public static void main(String[] args) {

        Student student1 = new Student("Sherlock", "Holmes", 12345, 34);
        Student student2 = new Student("John", "Watson", 12345, 30);
        Student student3 = new Student("James", "Moriarty", 12346, 38);

        // Comparing objects using equals()
        System.out.println(student1.equals(student2)); // true
        System.out.println(student1.equals(student3)); // false

        // Comparing hash codes
        System.out.println(student1.hashCode());
        System.out.println(student2.hashCode());
        System.out.println(student3.hashCode());

        // Printing object information
        System.out.println(student1);
    }
}

class Student {

    private String name;
    private String surname;
    private int id;
    private int age;

    public Student(String name, String surname, int id, int age) {
        this.name = name;
        this.surname = surname;
        this.id = id;
        this.age = age;
    }

    // Comparing Student objects using their IDs
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Student)) {
            return false;
        }

        Student student = (Student) obj;

        return this.id == student.id;
    }

    // Generating hash code using the ID
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Returning object information as a String
    @Override
    public String toString() {
        return "Name: " + name +
                ", Surname: " + surname +
                ", ID: " + id +
                ", Age: " + age;
    }
}
