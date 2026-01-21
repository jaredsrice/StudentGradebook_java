import java.util.Scanner; // Allows reading input from the keyboard

public class Main {

    public static void main(String[] args) 
    {

        // Set up the scanner to read what the user types
        Scanner scanner = new Scanner(System.in);

        // This object manages our list of students and their grades
        Gradebook gradebook = new Gradebook();

        // Try to load the data we saved from the last time the app was open
        gradebook.loadFromFile();

        // Extra line so the text doesn't look cramped
        System.out.println();

        System.out.println("Welcome to the Gradebook Application!");

        // This keeps the loop going until the user wants to quit
        boolean active = true;

        while (active) 
        {

            System.out.println();
            System.out.println("Student Gradebook Menu:");
            System.out.println("1. Add Student");
            System.out.println("2. Record Grade");
            System.out.println("3. View Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Save Gradebook");
            System.out.println("6. Exit");

            System.out.print("Please select an option (1-6): ");

            // Read the choice as a string first to avoid issues with the scanner
            String input = scanner.nextLine();

            System.out.println();

            int choice = 0;

            // Try to convert the text input into a number we can use
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("That's not a valid number. Please enter 1-6.");
                continue;
            }

            // Figure out which menu option was chosen
            if (choice == 1) {
                addStudentMenu(scanner, gradebook);

            } else if (choice == 2) {
                recordGradeMenu(scanner, gradebook);

            } else if (choice == 3) {
                viewStudentMenu(scanner, gradebook);

            } else if (choice == 4) {
                gradebook.displayAllStudents();

            } else if (choice == 5) {
                gradebook.saveToFile();

            } else if (choice == 6) {
                System.out.println("Exiting the program. Goodbye!");
                active = false; // This breaks the while loop

            } else {
                // If they typed a number like 9 or 0
                System.out.println("Invalid choice. Try again.");
            }
        }
        scanner.close();
    }

    // Helper method to get the ID and Name for a new student
    private static void addStudentMenu(Scanner scanner, Gradebook gradebook) 
    {

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine().trim();

        // Make sure they actually typed something in both fields
        if (id.isEmpty() || name.isEmpty()) 
        {
            System.out.println("Error: Student ID and Name cannot be empty.");
            return;
        }

        gradebook.addStudent(id, name);
    }

    // Helper method to find a student and add a score to their list
    private static void recordGradeMenu(Scanner scanner, Gradebook gradebook) 
    {

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        // Check the gradebook to see if this ID exists
        if (!gradebook.studentExists(id)) 
        {
            System.out.println("Student not found. Check the ID and try again.");
            return;
        }

        System.out.print("Enter grade (0 - 100): ");
        String gradeInput = scanner.nextLine().trim();

        double grade;

        // Try to turn the grade input into a decimal
        try 
        {
            grade = Double.parseDouble(gradeInput);
        } 
        catch (NumberFormatException e) 
        {
            System.out.println("Error: The grade must be a number.");
            return;
        }

        // Keep the grade within the 0-100 range
        if (grade < 0 || grade > 100) 
        {
            System.out.println("Error: Grade must be between 0 and 100.");
            return;
        }

        gradebook.addGrade(id, grade);
    }

    // Helper method to find and print info for just one student
    private static void viewStudentMenu(Scanner scanner, Gradebook gradebook) 
    {

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        gradebook.displayStudent(id);
    }
}