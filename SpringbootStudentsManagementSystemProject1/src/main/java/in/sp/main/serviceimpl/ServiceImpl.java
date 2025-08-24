package in.sp.main.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Student;
import in.sp.main.repository.StudentRepository;
import in.sp.main.services.StudentService;

@Service
public class ServiceImpl implements StudentService {

	@Autowired
	StudentRepository studentRepository;
	
	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		List<Student> list = studentRepository.findAll();
		
		return list;
	}

	@Override
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
		
	}

	@Override
	public Student getById(int id) {
	
		
		
		return studentRepository.findById(id).get();
	}

	@Override
	public void deleteById(int id) {
		studentRepository.deleteById(id);
		
	}

}
