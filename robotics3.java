public class robotics3
/* A simple class to demonstrate the Student class */
	{
				public static void main(String [] args)
                {
                    Student moshe = new Student("moshe", 20);
                    moshe.addGrade(90);
                    moshe.addGrade(80);
                    moshe.addGrade(95);
                    
                    Student sara = new Student("sara", 21);
                    sara.addGrade(85);
                    sara.addGrade(90);
                    sara.addGrade(88);

                    System.out.println("Total number of students: " + Student.getStudentCount()); // verify allStudent is updated

                    Student david = new Student("david", 22);
                    david.addGrade(70);
                    david.addGrade(75);
                    david.addGrade(80);

                    for (Student student : Student.getAllStudents())
                    {
                        System.out.println("Student: " + student.getName() + ", Average Grade: " + student.getAverage());
                    }
                    System.out.println("Total number of students: " + Student.getStudentCount());
                    System.out.println("Student Names: " + String.join(", ", Student.getStudentNames()));
                    String studentIds = "";
                    for (int id : Student.getStudentIds())
                    {
                        studentIds += id + ", ";
                    }
                    System.out.println("Student IDs: " + studentIds);
                }
    }