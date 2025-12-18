package Student.Management.System.Repository;


import Student.Management.System.Entity.Enumeriation.StudentStatus;
import Student.Management.System.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{

    List<Student> findByStatus(StudentStatus studentStatus);

}
