package edu.iu.p566.User_Service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import edu.iu.p566.User_Service.entity.StudentInstructor;

@Repository
public interface StudentInstructorRepository extends JpaRepository<StudentInstructor, Long> {

    Optional<StudentInstructor> findByStudentIdAndInstructorId(Long studentId, Long instructorId);

    List<StudentInstructor> findByStudentId(Long studentId);

    List<StudentInstructor> findByInstructorId(Long instructorId);

    List<StudentInstructor> findByStatus(String status);

    List<StudentInstructor> findByInstructorIdAndStatus(Long instructorId, String status);

    boolean existsByStudentIdAndInstructorId(Long studentId, Long instructorId);
}
