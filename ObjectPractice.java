class Person {
    private String name;
    private int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

class Employee extends Person {
    private String jobTitle;
    private double salary;
    private String designation;

    public Employee(String designation, String jobTitle, double salary, String name, int age) {
        super(name, age);
        this.designation = designation;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double calculateSalary(int month){
        return salary * month;
    }
}

public class ObjectPractice {
    public static void main(String[] args) {
        Person ritesh = new Person("ritesh", 22);
        System.out.print(ritesh.getName());
    }
}

