package ua.opnu;
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.function.Consumer;

public class task2 {};
class task4 { }
class Student {
    private String name;
    private String group;
    private int[] marks;
    public Student(String name, String group, int[] marks) {
        this.name = name;
        this.group = group;
        this.marks = marks;
    }
    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int[] getMarks() {
        return marks;
    }
    static Student[] filterStudents(
            Student[] students,
            Predicate<Student> predicate) {
        Student[] result = new Student[students.length];
        int count = 0;
        for (Student student : students) {
            if (predicate.test(student)) {
                result[count] = student;
                count++;
            }
        }
        return Arrays.copyOf(result, count);
    }
    static void forEach(Student[] students, Consumer<Student> action) {
        for (Student student : students) {
            action.accept(student);
        }
    }
    public static void main(String[] args){
        Student[] students = {
                new Student("Тарас Подопригора", "УП-251", new int[]{80, 90, 75}),
                new Student("Анна Коваленко", "УП-251", new int[]{85, 45, 90}),
                new Student("Микола Годовиченко", "УП-252", new int[]{100, 100, 100}),
                new Student("Мария Бондаренко", "УП-252", new int[]{50, 55, 90})
        };
        Predicate<Student> nd = student -> {
            for (int mark : student.getMarks()) {
                if (mark < 60) {
                    return false;
                }
            }
            return true;
        };
        Student[] result = filterStudents(students, nd);
        for (Student student : result) {
            System.out.println(student.getName());
        }
        System.out.println('\n');
        Consumer<Student> printName =
                student -> System.out.println(student.getName());
        forEach(students, printName);
    }
}
