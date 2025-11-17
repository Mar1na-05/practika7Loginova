
import Loginova.number1;
import Loginova.number2;
import Loginova.Student;
import Loginova.number4;
import Loginova.number5;

public class Main { public static void main(String[] args) {
    // Задание 1
    number1 Loginova = new number1("Логинова");
    Loginova.completeAssignment();
    Loginova.printAssignmentInfo();

    // Задание 2
    number2.compareDates();
    // Задание 3
    Student student = new Student("Марина Логинова", 20, new java.util.Date(100, 0, 18));
    System.out.println("=== Задание 3 ===");
    System.out.println(student.toString());
    System.out.println(student.toString("full"));
    System.out.println();

    // Задание 4
    number4.createDateAndCalendar();

    // Задание 5
    number5.comparePerformance();
}
}
