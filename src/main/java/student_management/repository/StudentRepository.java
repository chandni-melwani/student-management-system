package student_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import student_management.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // 🔍 Search students by name (case-insensitive and partial match)
    List<Student> findByNameContainingIgnoreCase(String name);
}