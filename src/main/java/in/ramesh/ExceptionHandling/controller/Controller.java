package in.ramesh.ExceptionHandling.controller;

import in.ramesh.ExceptionHandling.dto.StudentRequestDTO;
import in.ramesh.ExceptionHandling.dto.StudentResponseDTO;
import in.ramesh.ExceptionHandling.entity.Student2;
import in.ramesh.ExceptionHandling.service.Service;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class Controller {
    Service service;
    @Autowired
    public Controller(Service service) {
        this.service = service;
    }

    // save student data into db
    @PostMapping()
    public StudentResponseDTO addStudent(@Valid @RequestBody StudentRequestDTO studentRequestDTO) {
        // here we used @Valid annotation for validate client request like Name should not be empty or emails should be in proper formate etc.
        // and that validations are written in StudentRequestDTO and here only triggered that validation by applying @Valid annotation
        StudentResponseDTO addedstudent = service.addStudent(studentRequestDTO);
        return addedstudent;
    }


    // read a particular Student data
    @GetMapping("{id}")
    public ResponseEntity<StudentResponseDTO> getStudent(@PathVariable int id) {
        StudentResponseDTO studentres = service.getStudent(id);
        return ResponseEntity.ok().body(studentres);
    }


    // read all student data
    @GetMapping()
    public List<Student2> getAllStudents() {
        return service.getAllStudents();
    }


    // update student data with id
    @PatchMapping("{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(@RequestBody Student2 student2, @PathVariable int id) {
        StudentResponseDTO updatedStudent = service.updateStudent(student2,id);
        return ResponseEntity.ok().body(updatedStudent);
    }


    // delete particular student data
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
         service.deleteStudent(id);
         return ResponseEntity.noContent().eTag("Deleted Successfully").build();
    }

    // soft delete a Student data
    @PatchMapping("/soft/{id}")  // patch method is  for update only single column into the table in db
    public ResponseEntity<String> softDeleteStudents(@PathVariable int id) {
        service.softDeleteStudent(id);
        return ResponseEntity.noContent().eTag("Deleted Successfully").build();
    }
}
