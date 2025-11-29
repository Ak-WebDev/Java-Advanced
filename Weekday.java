import java.util.Scanner;
public class Weekday{
     String[] DAYS = {
            "Sunday", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday"
    };

    public String getDayName(int index) {
        return DAYS[index];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day index (0 for Sunday ... 6 for Saturday): ");
        String line = sc.nextLine().trim();
        try {
            int idx = Integer.parseInt(line);
            try {
                Weekday weekday= new Weekday();
                String day = weekday.getDayName(idx);
                System.out.println("Day at index " + idx + " is: " + day);
            } catch (ArrayIndexOutOfBoundsException exception) {
                System.out.println("Index out of range. Please enter a value between 0 and 6.");
            }
        } catch (NumberFormatException exception1) {
            System.out.println("Invalid input. Please enter an integer between 0 and 6.");
        }
    }
}
