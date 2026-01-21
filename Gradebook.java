import java.util.HashMap; // Used to find students using their ID
import java.io.BufferedReader; // Reads the file line by line
import java.io.FileReader;     // Needed to open the file for reading
import java.io.FileWriter;     // Needed to open the file for writing
import java.io.PrintWriter;    // Makes writing text to a file much easier

public class Gradebook 
{

    // This map links a Student ID (String) to a Student object
    private HashMap<String, Student> students;

    // The name of the file where we store the data
    private String fileName;

    // Constructor: sets up the empty map and the filename
    public Gradebook() 
    {
        students = new HashMap<String, Student>();
        fileName = "gradebook.txt"; // Keeping it simple with a local text file
    }

    // Method to create a new student and put them in our map
    public void addStudent(String id, String name) 
    {

        // Make sure we don't accidentally overwrite an existing student
        if (students.containsKey(id)) 
        {
            System.out.println("A student with that ID already exists.");
            return;
        }

        Student student = new Student(id, name);
        students.put(id, student);

        System.out.println("Student added.");
    }

    // Quick helper to check if an ID is in our map
    public boolean studentExists(String id) 
    {
        return students.containsKey(id);
    }

    // Finds a student by ID and adds a grade to their internal list
    public void addGrade(String id, double grade) 
    {

        Student student = students.get(id);

        if (student == null) 
        {
            System.out.println("Student not found.");
            return;
        }

        student.addGrade(grade);
        System.out.println("Grade added.");
    }

    // Prints out the full profile of one student
    public void displayStudent(String id) 
    {

        Student student = students.get(id);

        if (student == null) 
        {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Grades: " + student.getGradesAsString());

        // Check if they have grades so we don't print "0.00" for an empty list
        if (student.getGradeCount() == 0) 
        {
            System.out.println("Average: No grades yet");
        } 
        else 
        {
            // Limits the average to 2 decimal places
            System.out.println("Average: " + String.format("%.2f", student.getAverage()));
        }
    }

    // Loops through every student in the map and prints a summary
    public void displayAllStudents() 
    {

        if (students.size() == 0) 
        {
            System.out.println("No students in the gradebook.");
            return;
        }

        // Iterate through all IDs in the HashMap
        for (String id : students.keySet()) 
        {
            Student student = students.get(id);

            String averageText;
            if (student.getGradeCount() == 0) 
            {
                averageText = "No grades";
            } 
            else 
            {
                averageText = String.format("%.2f", student.getAverage());
            }

            System.out.println(student.getId() + " - " + student.getName() + " (Avg: " + averageText + ")");
        }
    }

    // Writes all the current data out to gradebook.txt
    public void saveToFile() 
    {

        try 
        {
            // PrintWriter makes it easy to write strings just like System.out.println
            PrintWriter writer = new PrintWriter(new FileWriter(fileName));

            for (String id : students.keySet()) 
            {
                Student student = students.get(id);

                // We use "|" as a separator because names or IDs might have spaces
                writer.print(student.getId());
                writer.print("|");
                writer.print(student.getName());
                writer.print("|");
                writer.println(student.getGradesAsString());
            }

            writer.close(); // Important: must close to actually save the file!
            System.out.println("Gradebook saved.");

        } 

        catch (Exception e) 
        {
            System.out.println("Error saving gradebook.");
        }
    }

    // Reads the file and recreates the Student objects in memory
    public void loadFromFile() 
    {

        try 
        {
            BufferedReader reader = new BufferedReader(new FileReader(fileName));

            // Start with a fresh map so we don't have duplicates
            students.clear();
            String line = reader.readLine();

            while (line != null) 
            {

                // Split the line using the "|" character we used in saveToFile
                String[] parts = line.split("\\|");

                if (parts.length >= 2) 
                {
                    String id = parts[0];
                    String name = parts[1];

                    Student student = new Student(id, name);

                    // If there's a third part, it's the list of grades (comma-separated)
                    if (parts.length == 3 && !parts[2].isEmpty()) 
                    {
                        String[] gradeValues = parts[2].split(",");

                        for (int i = 0; i < gradeValues.length; i++) 
                        {
                            try 
                            {
                                // Turn each string grade back into a double
                                student.addGrade(Double.parseDouble(gradeValues[i]));
                            } 
                            catch (NumberFormatException e) 
                            {
                                // Skip this one if it's not a valid number
                            }
                        }
                    }

                    students.put(id, student);
                }

                line = reader.readLine(); // Move to the next line in the file
            }

            reader.close();
            
            System.out.println();

            System.out.println("Gradebook loaded.");

        } 

        catch (Exception e) 
        {
            // This usually means the file doesn't exist yet, which is fine
            System.out.println("No saved gradebook found.");
        }
    }
}