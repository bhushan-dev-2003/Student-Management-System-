package com.Stud.Reprository;

 
import org.springframework.data.jpa.repository.JpaRepository;
 
import com.Stud.Entity.Students;

public interface StudentReprository extends JpaRepository<Students, Integer> {

 
}
