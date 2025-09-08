package com.nanawally.WebService_Uppgifter_Lektion_8.repository;

import com.nanawally.WebService_Uppgifter_Lektion_8.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long>{
    Optional <Student> findStudentById (Long id);
    Optional<Student> findStudentByEmail(String email);

}
