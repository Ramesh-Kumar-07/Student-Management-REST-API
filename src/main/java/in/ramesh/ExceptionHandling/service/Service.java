package in.ramesh.ExceptionHandling.service;

import in.ramesh.ExceptionHandling.dto.StudentRequestDTO;
import in.ramesh.ExceptionHandling.dto.StudentResponseDTO;
import in.ramesh.ExceptionHandling.entity.Student2;
import in.ramesh.ExceptionHandling.exception.ResourceNotFoundException;
import in.ramesh.ExceptionHandling.repository.Repository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Service
public class Service {
    Repository repository;
    @Autowired
    public Service(Repository repository) {
        this.repository = repository;
    }

    public StudentResponseDTO addStudent(StudentRequestDTO studentReqDTO) {
        /*
            we want to receive data in DTO form and then handle it in Entity and then send also into ResponseDto
            so we need to map RequestDto to Entity and sent to Repository and then again convert/map into Entity to ResponseDto.
            now here we need to Convert Request DTO into Entity
            Standard approach is to create some other classes that convert or map DTO to Entity and also vice versa
            but here we can do it in Service class.
        */
        Student2 student = mapToEntity(studentReqDTO); // Map requestDto to Entity
        Student2 studentResp = repository.save(student);
        return mapToRespDTO(studentResp,"Student added successfully");

    }

    public List<Student2> getAllStudents() {
        return repository.findByAndDeletedIsFalse();
    }

    public StudentResponseDTO getStudent(int id) {
        Student2 student = repository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id : "+id+" not found"));
        return mapToRespDTO(student,"Student found successfully");
//      if student data not found then it throws ResourceNotFoundException that is custom exception
//      created by us in ~/exception/ResourceNotFoundException class otherwise it send data to client


//        without custom exception handler ->
//        Optional<Student2> studentres = repository.findByIdAndDeletedIsFalse(id);
//        if (studentres.isPresent()) {
//            return mapToRespDTO(studentres.get(), "Student found successfully");
//        }
//        return null;
    }


    public StudentResponseDTO updateStudent(Student2 student, int id) {
        Student2 isAvailStudent = repository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(()-> new ResourceNotFoundException("Student with id : "+id+" not found"));

        student.setDeleted(false);
        if (student.getName() != null) {
            isAvailStudent.setName(student.getName());
        }

        if (student.getMobile() != 0) {
            isAvailStudent.setMobile(student.getMobile());
        }

        if (student.getCourse() != null) {
            isAvailStudent.setCourse(student.getCourse());
        }

        if (student.getAddress() != null) {
            isAvailStudent.setAddress(student.getAddress());
        }
        Student2 updatedStudent = repository.save(isAvailStudent);
        return mapToRespDTO(updatedStudent,"Student updated successfully");
    }

    public void deleteStudent(int id) {
        repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Student with id : "+id+" not found"));
        repository.deleteById(id);
    }

    public void softDeleteStudent(int id) {
        Student2 isAvailStudent = repository.findByIdAndDeletedIsFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with id : "+id+" not found"));

        isAvailStudent.setDeleted(true);
        repository.save(isAvailStudent);
    }

    private Student2 mapToEntity(StudentRequestDTO studentReqDTO) {
        Student2 student = new Student2();
        student.setDeleted(false);
        student.setAddress(studentReqDTO.getAddress());
        student.setEmail(studentReqDTO.getEmail());
        student.setName(studentReqDTO.getName());
        student.setCourse(studentReqDTO.getCourse());
        student.setMobile(studentReqDTO.getMobile());
        student.setRoll_no(studentReqDTO.getRoll_no());
        return student;
    }
    private StudentResponseDTO mapToRespDTO(Student2 student, String message) {
        StudentResponseDTO studentRespDTO = new StudentResponseDTO();
        studentRespDTO.setId(student.getId());
        studentRespDTO.setAddress(student.getAddress());
        studentRespDTO.setName(student.getName());
        studentRespDTO.setCourse(student.getCourse());
        studentRespDTO.setMobile(student.getMobile());
        studentRespDTO.setRoll_no(student.getRoll_no());
        studentRespDTO.setEmail(student.getEmail());
        studentRespDTO.setMassage(message);
        return studentRespDTO;
    }
}
