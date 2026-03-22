import java.util.*;

class StudentGradeManagement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // HashMap to store student name and grade
        HashMap<String, Integer> studentMap = new HashMap<>();

        int choice = 0;

        do {
            try {
                System.out.println("\n===== Student Grade Management System =====");
                System.out.println("1. Add Student");
                System.out.println("2. Display Students");
                System.out.println("3. Sort Students by Grade");
                System.out.println("4. Generate Report");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                
                choice = sc.nextInt();
                sc.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter student name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter grade: ");
                        int grade = sc.nextInt();

                        studentMap.put(name, grade);
                        System.out.println("Student added successfully!");
                        break;

                    case 2:
                        System.out.println("\n--- Student List ---");
                        if (studentMap.isEmpty()) {
                            System.out.println("No data available.");
                        } else {
                            studentMap.forEach((k, v) -> System.out.println(k + " : " + v));
                        }
                        break;

                    case 3:
                        if (studentMap.isEmpty()) {
                            System.out.println("No data available to sort.");
                        } else {
                            // Convert HashMap to List
                            List<Map.Entry<String, Integer>> list = new ArrayList<>(studentMap.entrySet());

                            // Modern Sort: Descending order (High to Low)
                            list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

                            System.out.println("\n--- Sorted Students (High to Low) ---");
                            for (Map.Entry<String, Integer> entry : list) {
                                System.out.println(entry.getKey() + " : " + entry.getValue());
                            }
                        }
                        break;

                    case 4:
                        System.out.println("\n--- Report ---");
                        if (studentMap.isEmpty()) {
                            System.out.println("No data available.");
                        } else {
                            int total = 0;
                            int highest = Integer.MIN_VALUE;
                            int lowest = Integer.MAX_VALUE;

                            for (int g : studentMap.values()) {
                                total += g;
                                if (g > highest) highest = g;
                                if (g < lowest) lowest = g;
                            }

                            double average = (double) total / studentMap.size();

                            System.out.println("Total Students: " + studentMap.size());
                            System.out.println("Average Grade: " + String.format("%.2f", average));
                            System.out.println("Highest Grade: " + highest);
                            System.out.println("Lowest Grade: " + lowest);
                        }
                        break;

                    case 5:
                        System.out.println("Exiting program...");
                        break;

                    default:
                        System.out.println("Invalid choice! Please select 1-5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid numeric value.");
                sc.nextLine(); // Clear the invalid input from the buffer
                choice = 0;    // Reset choice to keep the loop going
            }

        } while (choice != 5);

        sc.close();
    }
}