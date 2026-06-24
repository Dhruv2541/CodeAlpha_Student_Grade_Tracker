package com.codealpha.gradetracker.model;
import java.util.ArrayList;

public class Student 
{

    private String name;

    private ArrayList<Double> grades;

    public Student(String name) 
    {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public ArrayList<Double> getGrades() 
    {
        return grades;
    }

    public void setGrades(ArrayList<Double> grades) 
    {
        this.grades = grades;
    }

    public void addGrade(double grade) 
    {
        grades.add(grade);
    }

    public double getAverage() 
    {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    public double getHighestGrade() 
    {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double max = grades.get(0);
        for (double grade : grades) {
            if (grade > max) {
                max = grade;
            }
        }
        return max;
    }

    public double getLowestGrade() 
    {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double min = grades.get(0);
        for (double grade : grades) {
            if (grade < min) {
                min = grade;
            }
        }
        return min;
    }

    public String toString() 
    {
        return "Student{" +
                "name='" + name + '\'' +
                ", grades=" + grades +
                ", average=" + String.format("%.2f", getAverage()) +
                '}';
    }
}
