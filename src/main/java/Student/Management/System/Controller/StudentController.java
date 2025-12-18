package Student.Management.System.Controller;

import Student.Management.System.Entity.Enumeriation.StudentStatus;
import Student.Management.System.Entity.Student;
import Student.Management.System.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/create")
    public Student create(@RequestBody Student student){
        return studentService.create(student);
    }

    @GetMapping("/getallactive")
    public List<Student> getActiveStudents() {
        return studentService.getActiveStudents();
    }


    @PutMapping("/student/{id}/block")
    public Student blockStudent(@PathVariable Long id) {
        return studentService.block(id);
    }

    @PutMapping("/{id}/unblock")
    public Student unblockStudent(@PathVariable Long id) {
        return studentService.unblock(id);
    }
}

