package in.ramesh.ExceptionHandling.repository;

import in.ramesh.ExceptionHandling.entity.Student2;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

@org.springframework.stereotype.Repository
public interface Repository extends JpaRepository<Student2, Integer> {

    Optional<Student2> findByIdAndDeletedIsFalse(int id);

    List<Student2> findByAndDeletedIsFalse();

//    void saveDeletedIsTrue(int id);

//    this method is only declared by programmer but its body definition is created by Spring JPA itself that's looks like a magic  
}
