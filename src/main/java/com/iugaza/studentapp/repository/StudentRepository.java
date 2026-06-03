// Student: Mohammed Hammouda | ID: 120230487
package com.iugaza.studentapp.repository;

import com.iugaza.studentapp.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
}
