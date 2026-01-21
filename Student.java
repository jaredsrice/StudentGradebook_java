import java.util.ArrayList; // Used to store the dynamic list of grades

public class Student {

    // These variables hold the data for each student object
    private String id;
    private String name;
    private ArrayList<Double> grades;

    // Constructor: Sets up the student with their ID and Name when first created
    public Student(String id, String name) 
    {
        this.id = id;
        this.name = name;
        // Initialize the list so we have a place to put numbers later
        grades = new ArrayList<Double>();
    }

    // Getter for the ID
    public String getId() 
    {
        return id;
    }

    // Getter for the name
    public String getName() 
    {
        return name;
    }

    // Simple method to push a new grade into the ArrayList
    public void addGrade(double grade) 
    {
        grades.add(grade);
    }

    // Tells us how many assignments have been graded so far
    public int getGradeCount() 
    {
        return grades.size();
    }

    // Math logic to figure out the average
    public double getAverage() 
    {

        // Check for 0 to avoid a "divide by zero" error
        if (grades.size() == 0) 
        {
            return 0.0;
        }

        double total = 0.0;

        // Loop through the list and add every grade to the running total
        for (int i = 0; i < grades.size(); i++) 
        {
            total += grades.get(i);
        }

        // Final calculation: sum divided by how many grades there are
        return total / grades.size();
    }

    // Turns the list of numbers into one string for easy saving/printing
    public String getGradesAsString() 
    {

        if (grades.size() == 0) 
        {
            return "";
        }

        String result = "";

        for (int i = 0; i < grades.size(); i++) 
        {
            result += grades.get(i);

            // Only add a comma if we aren't at the very last grade
            if (i < grades.size() - 1) 
            {
                result += ",";
            }
        }

        return result;
    }
}