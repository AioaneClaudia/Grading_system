import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        System.out.println("AUFGABE 1:");
        int[] grades = {29, 37, 38, 41, 84, 67};
        int[] failing_grades = Grading.FailingGrades(grades);
        System.out.print("Failing Grades:");
        for (int i = 0; i < failing_grades.length; i++) {
            System.out.print(failing_grades[i] + " ");
        }
        System.out.println();

        System.out.println();
        System.out.println("Average:" + Grading.Average(grades));

        System.out.println();
        int[] rounded_grades = Grading.RoundedGrades(grades);
        System.out.print("Rounded Grades:");
        for (int i = 0; i < rounded_grades.length; i++) {
            System.out.print(rounded_grades[i] + " ");
        }
        System.out.println();

        System.out.println();
        System.out.println("Highest Rounded Grade:" + Grading.highest_rounded_grade(grades));
    }
}
