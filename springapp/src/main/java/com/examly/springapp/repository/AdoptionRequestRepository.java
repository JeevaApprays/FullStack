// springapp/src/main/java/com/examly/springapp/repository/AdoptionRequestRepository.java
package com.examly.springapp.repository;

import com.examly.springapp.model.AdoptionRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdoptionRequestRepository extends JpaRepository<AdoptionRequest,Long> { }
