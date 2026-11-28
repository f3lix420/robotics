import java.util.ArrayList;
public class Student
/* A class representing a student with a name, ID, and grades */
{
    private String name;
    private int id;
    private ArrayList<Double> grades;
    private static ArrayList<Student> allStudents = new ArrayList<>();

    public Student(String name, int id) // initialize a student with a name and ID
    {
        this.name = name; 
        this.id = id;
        this.grades = new ArrayList<>(); // Initialize with an empty list
        allStudents.add(this);
    }
        
    public Student(String name, int id, ArrayList<Double> grades) // initialize a student with a name, ID, and grades
    {
        this.name = name;
        this.id = id;
        this.grades = grades;
        allStudents.add(this);
    }


    public String getName() // get the name of the student
    {
        return name;
    }

    public int getId() // get the ID of the student
    {
        return id;
    }
    
    public ArrayList<Double> getGrades() // get the grades of the student
    {
        return grades;
    }

    public static ArrayList<Student> getAllStudents() // get all students
    {
        return allStudents;
    }

    public static String[] getStudentNames() // get the names of all students
    {
        String[] names = new String[allStudents.size()];
        for (int i = 0; i < allStudents.size(); i++)
        {
            names[i] = allStudents.get(i).getName();
        }
        return names;
    }

    public static int getStudentCount() // get the number of students
    {
        return allStudents.size();
    }

    public static int[] getStudentIds() // get the IDs of all students
    {
        int[] ids = new int[allStudents.size()];
        for (int i = 0; i < allStudents.size(); i++)
        {
            ids[i] = allStudents.get(i).getId();
        }
        return ids;
    }

    public double getAverage() // get the average grade of the student
	{
			if (grades.size() == 0)
			{
				return 0;
			}
			double sum = 0;
			for (double num : grades)
			{
				sum = sum + num;
			}
			return sum/grades.size();
	}
    public void addGrade(double grade) // add a grade to the student's grades
    {
        grades.add(grade);
    }

}