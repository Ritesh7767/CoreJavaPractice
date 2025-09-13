
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


class Student implements Comparable<Student> {
    private int roll;
    private String name;

    Student(int roll, String name){
        this.roll = roll;
        this.name = name;
    }

    // @Override
    // public int compareTo(Student otherStudent){
    //     return this.roll - otherStudent.roll;
    // }

    @Override
    public int compareTo(Student otherStudent){
        return otherStudent.roll - this.roll;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Student{");
        sb.append("roll=").append(roll);
        sb.append(", name=").append(name);
        sb.append('}');
        return sb.toString();
    }
}

public class ComparableDemo {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        // for(int i = 10; i > 0; i--) {
        //     students.add(new Student(i, "student" + i));
        // }

        for(int i = 1; i < 10; i++){
            students.add(new Student(i, "student" + i));
        }

        System.out.println(students);
        Collections.sort(students);
        System.out.println(students);
    }
}