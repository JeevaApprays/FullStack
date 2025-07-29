// springapp/src/main/java/com/examly/springapp/repository/PetRepository.java
package com.examly.springapp.repository;

import com.examly.springapp.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet,Long> { }
