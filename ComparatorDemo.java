import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Airplance {
    private int flightNumber;
    private String destination;
    private LocalTime departureTime;
    private int delay;

    public Airplance(LocalTime departureTime, String destination, int flightNumber) {
        this.departureTime = departureTime;
        this.destination = destination;
        this.flightNumber = flightNumber;
        this.delay = 0;
    }

    public int getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(int flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalTime getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(LocalTime departureTime) {
        this.departureTime = departureTime;
    }

    public void setDelay(int delay){
        this.delay = delay;
        departureTime.plusMinutes(delay);
    }

    public void flightStatus(){
        LocalDateTime currentTime = LocalDateTime.now();

        if (delay == 0) System.out.print("Flight is on time"); 
        else System.out.println("Flight is delayed by " + delay + ".");
    }
}

class Employee {
    private int id;
    private String username;
    private double salary;

    public Employee(int id, double salary, String username) {
        this.id = id;
        this.salary = salary;
        this.username = username;
    }
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public double getSalary() {
        return salary;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Employee{");
        sb.append("id=").append(id);
        sb.append(", username=").append(username);
        sb.append(", salary=").append(salary);
        sb.append('}');
        return sb.toString();
    }
}

class IdSorting implements Comparator<Employee> {
    @Override
    public int compare(Employee emp1, Employee emp2){
        return emp1.getId() - emp2.getId();
    }
}

class SalarySorting implements Comparator<Employee> {
    @Override
    public int compare(Employee emp1, Employee emp2){
        return (int) (emp2.getSalary() - emp1.getSalary());
    }
}

class UsernameSorting implements Comparator<Employee> {
    @Override
    public int compare(Employee emp1, Employee emp2){
        return emp2.getUsername().compareTo(emp1.getUsername());
    }
}

public class ComparatorDemo {
    public static void main(String[] args) {

        List<Employee> emps = new ArrayList<>();

        Employee emp1 = new Employee(7643, 50000, "ankit");
        Employee emp2 = new Employee(7656, 40000, "Sukesh");
        Employee emp3 = new Employee(4384, 35000, "Mayur");
        Employee emp4 = new Employee(4383, 56000, "Deepak");

        // emps.addAll(new ArrayList<>(){emp1, emp2, emp3, emp4});
        emps.addAll(Arrays.asList(emp1, emp2, emp3, emp4));

        // System.out.println(emps);

        // Collections.sort(emps, new IdSorting());
        // System.out.println("Sorting based on id");
        // System.out.println(emps);

        // Collections.sort(emps, new UsernameSorting());
        // System.out.println("Sorting based on name");
        // System.out.println(emps);

        // Collections.sort(emps, new SalarySorting());
        // System.out.println("Sorting based on salary");
        // System.out.println(emps);

        // Collections.sort(emps, (Employee emp1, Employee emp2) -> emp1.getId() - emp2.getId());
        Collections.sort(emps, (Employee e1, Employee e2) -> e1.getId() - e2.getId());
        System.out.println(emps);
    }
}