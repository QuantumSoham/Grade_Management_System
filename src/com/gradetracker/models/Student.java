package com.gradetracker.models;

import java.util.HashMap;
import java.util.Map;

public class Student extends Person
{
	private Map<String, Double> grades;
	
	public Student(int id,String name)
	{
		super(id,name);
		grades=new HashMap<>();
	}
	
	public void addGrade(String subject, double marks)
	{
		grades.put(subject, marks);
	}
	
	public Map<String, Double> getGrades()
	{
		return grades;
	}
	
	public double getAverage()
	{
		if(grades.isEmpty()) return 0.0;
		double sum=0;
		for(double mark:grades.values())
		{
			sum+=mark;
		}
		return sum/grades.size();
		
	}
	
	@Override
	public String toString()
	{
		return super.toString() + " | Avg: " + String.format("%.2f", getAverage());
	}
}