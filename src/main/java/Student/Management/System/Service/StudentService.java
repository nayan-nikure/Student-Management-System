package Student.Management.System.Service;

import Student.Management.System.Entity.Enumeriation.StudentStatus;
import Student.Management.System.Entity.Student;
import Student.Management.System.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    public StudentRepository studentRepository;


    public List<Student> getActiveStudents() {
        return studentRepository.findByStatus(StudentStatus.ACTIVE);
    }

    public Student create(Student student) {
        student.setStatus(StudentStatus.ACTIVE);
        return studentRepository.save(student);
    }


    public Student block(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        student.setStatus(StudentStatus.BLOCK);
        return studentRepository.save(student);
    }


    public Student unblock(Long id) {
        Student student=studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Student not found"));
        student.setStatus(StudentStatus.ACTIVE);
        return studentRepository.save(student);
    }

    }
