package com.gradetracker.services;

import com.gradetracker.models.Student;
import com.gradetracker.exceptions.StudentNotFoundException;
import java.util.*;

public class GradeService 
{
	private StudentService studentService;
	public GradeService(StudentService service)
	{
		this.studentService=service;
	}
	
	public void addGrade(int studentId,String subject,double marks) throws StudentNotFoundException
	{
	 Student s=studentService.getStudent(studentId);
	 s.addGrade(subject, marks);
	}
	
	public void printReport()
	{
		List<Student>all=studentService.getAllStudents();
		all.sort((a, b) -> Double.compare(b.getAverage(), a.getAverage()));

        System.out.println("\n---- Student Report ----");
        for (Student s : all) {
            System.out.println(s);
	}
	}
	
}
