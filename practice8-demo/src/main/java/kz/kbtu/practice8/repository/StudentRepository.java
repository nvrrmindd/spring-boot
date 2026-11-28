package kz.kbtu.practice8.repository;

import kz.kbtu.practice8.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
