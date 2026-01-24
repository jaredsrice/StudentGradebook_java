import java.util.ArrayList; // Used to store the dynamic list of grades

public class Student {

    private String id;
    private String name;
    private ArrayList<Double> grades;

    // Student Constructor
    public Student(String id, String name) 
    {
        this.id = id;
        this.name = name;
        
        grades = new ArrayList<Double>();
    }

    // Getters for ID and Name

    public String getId() 
    {
        return id;
    }

    public String getName() 
    {
        return name;
    }


    public void addGrade(double grade) 
    {
        grades.add(grade);
    }

    // Graded assignments # for average calculation
    public int getGradeCount() 
    {
        return grades.size();
    }

    // Average calc
    public double getAverage() 
    {

        if (grades.size() == 0) 
        {
            return 0.0;
        }

        double total = 0.0;

        for (int i = 0; i < grades.size(); i++) 
        {
            total += grades.get(i);
        }

        return total / grades.size();
    }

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

            if (i < grades.size() - 1) 
            {
                result += ",";
            }
        }

        return result;
    }
}