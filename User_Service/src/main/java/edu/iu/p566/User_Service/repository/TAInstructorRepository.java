package edu.iu.p566.User_Service.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.iu.p566.User_Service.entity.TAInstructor;

@Repository
public interface TAInstructorRepository extends JpaRepository<TAInstructor, Long> {
    
    Optional<TAInstructor> findByTaId(Long taId);
    
    boolean existsByTaId(Long taId);
}