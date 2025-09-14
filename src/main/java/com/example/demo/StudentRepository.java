package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
// Data Access Object (DAO)
@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

}
