package in.sp.main.services;

import java.util.List;

import in.sp.main.entities.Student;

public interface StudentService
{

	public List<Student> getAllStudents();
	
	public Student saveStudent(Student student);
	
	public Student getById(int id);
	
	public void deleteById(int id);
}
