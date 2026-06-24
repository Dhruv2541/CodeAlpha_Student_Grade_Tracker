package com.codealpha.gradetracker.service;
import com.codealpha.gradetracker.model.Student;
import java.util.ArrayList;

public class GradeTracker 
{

    private ArrayList<Student> students;

    public GradeTracker() 
    {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) 
    {
        students.add(student);
    }

    public boolean removeStudent(String name) 
    {
        Student student = findStudent(name);
        if (student != null) {
            students.remove(student);
            return true;
        }
        return false;
    }

    public Student findStudent(String name) 
    {
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name.trim())) 
            {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> getAllStudents() 
    {
        return students;
    }

    public double getClassAverage() 
    {
        double totalSum = 0;
        int totalEntries = 0;
        for (Student s : students) 
        {
            for (double grade : s.getGrades()) 
            {
                totalSum += grade;
                totalEntries++;
            }
        }
        return totalEntries == 0 ? 0.0 : totalSum / totalEntries;
    }

    public double getClassHighestGrade() 
    {
        double highest = 0.0;
        boolean hasGrades = false;
        for (Student s : students) 
        {
            if (!s.getGrades().isEmpty()) 
            {
                double studentMax = s.getHighestGrade();
                if (!hasGrades || studentMax > highest) 
                {
                    highest = studentMax;
                    hasGrades = true;
                }
            }
        }
        return highest;
    }

    public double getClassLowestGrade() 
    {
        double lowest = 0.0;
        boolean hasGrades = false;
        for (Student s : students) 
        {
            if (!s.getGrades().isEmpty()) 
            {
                double studentMin = s.getLowestGrade();
                if (!hasGrades || studentMin < lowest) 
                {
                    lowest = studentMin;
                    hasGrades = true;
                }
            }
        }
        return lowest;
    }

    public Student getTopStudent() 
    {
        if (students.isEmpty()) 
        {
            return null;
        }
        Student top = null;
        double highestAvg = -1.0;
        for (Student s : students) 
        {
            if (!s.getGrades().isEmpty()) 
            {
                double avg = s.getAverage();
                if (top == null || avg > highestAvg) 
                {
                    highestAvg = avg;
                    top = s;
                }
            }
        }
        return top;
    }

    public void displayAllGrades() 
    {
        if (students.isEmpty()) 
        {
            System.out.println("No students found in the tracker.");
            return;
        }
        System.out.println("\n================================== STUDENT SUMMARY REPORT ==================================");
        System.out.printf("%-20s | %-40s | %-8s | %-8s | %-8s\n", "Student Name", "Grades", "Average", "Highest", "Lowest");
        System.out.println("--------------------------------------------------------------------------------------------");
        for (Student s : students) 
        {
            String gradesStr = s.getGrades().toString();
            if (gradesStr.length() > 40) 
            {
                gradesStr = gradesStr.substring(0, 37) + "...";
            }
            if (s.getGrades().isEmpty()) 
            {
                System.out.printf("%-20s | %-40s | %-8s | %-8s | %-8s\n",
                        s.getName(), "No grades entered", "N/A", "N/A", "N/A");
            } 
            else 
            {
                System.out.printf("%-20s | %-40s | %-8.2f | %-8.2f | %-8.2f\n",
                        s.getName(), gradesStr, s.getAverage(), s.getHighestGrade(), s.getLowestGrade());
            }
        }
        System.out.println("============================================================================================\n");
    }
}
