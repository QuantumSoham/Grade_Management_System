package com.gradetracker.services;

import com.gradetracker.models.Student;
import com.gradetracker.exceptions.StudentNotFoundException;
import java.util.*;

public class StudentService {
    private Map<Integer, Student> students = new HashMap<>();

    public void addStudent(Student s) {
        students.put(s.getId(), s);
    }

    public Student getStudent(int id) throws StudentNotFoundException {
        if (!students.containsKey(id))
            throw new StudentNotFoundException("No student found with ID: " + id);
        return students.get(id);
    }

    public List<Student> getAllStudents() {
        return new ArrayList<>(students.values());
    }

    public void removeStudent(int id) throws StudentNotFoundException {
        if (!students.containsKey(id))
            throw new StudentNotFoundException("No student found with ID: " + id);
        students.remove(id);
    }
}
