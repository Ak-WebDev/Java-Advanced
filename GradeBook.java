import java.util.*;

public class GradeBook{
    private final HashMap<String, Integer> grades = new HashMap<>();

    public void addStudent(String name, int grade) {
        grades.put(name, grade);
        System.out.println("Added/Updated: " + name + " -> " + grade);
    }

    public boolean removeStudent(String name) {
        if (grades.containsKey(name)) {
            grades.remove(name);
            System.out.println("Removed: " + name);
            return true;
        } else {
            System.out.println("Student not found: " + name);
            return false;
        }
    }

    public void displayGrade(String name) {
        Integer g = grades.get(name);
        if (g == null) {
            System.out.println("No grade found for student: " + name);
        } else {
            System.out.println(name + "'s grade: " + g);
        }
    }

    public void displayAll() {
        if (grades.isEmpty()) {
            System.out.println("GradeBook is empty.");
            return;
        }
        System.out.println("All students:");
        for (Map.Entry<String,Integer> e : grades.entrySet()) {
            System.out.println(" - " + e.getKey() + ": " + e.getValue());
        }
    }

    public static void main(String[] args) {
        GradeBook gb = new GradeBook();
        gb.addStudent("Akhilesh", 92);
        gb.addStudent("Priya", 85);
        gb.addStudent("Ramesh", 78);

        gb.displayAll();

        gb.displayGrade("Priya");
        gb.displayGrade("Unknown");

        gb.removeStudent("Ramesh");
        gb.removeStudent("NonExistent");
        gb.displayAll();

        gb.addStudent("Priya", 88); // update
        gb.displayGrade("Priya");
    }
}
