package edu.iu.p566.User_Service.service;

import java.util.List;
import java.util.Optional;

import edu.iu.p566.User_Service.entity.StudentInstructor;
import edu.iu.p566.User_Service.entity.User;


public interface UserService {

    User createUser(User user, String rawPassword);
    User getUserById(Long id);
    List<User> getAllUsers();
    void deleteUser(Long id);
    Optional<User> findByEmail(String email);
    Optional<List<User>> findByProfessors();
    List<User> getPendingUsers();
    List<User> getPendingUsersByRole(int roleId); 
    User approveUser(Long userId);
    User getTAAssignedInstructor(Long taId);
    User rejectUser(Long userId);


    StudentInstructor createStudentInstructorMapping(Long studentId, Long instructorId);
    List<StudentInstructor> getPendingStudentInstructorMappings();
    List<StudentInstructor> getStudentInstructorMappingsByInstructor(Long instructorId);
    List<StudentInstructor> getStudentInstructorMappingsByStudent(Long studentId);
    StudentInstructor approveStudentInstructorMapping(Long mappingId);
    StudentInstructor rejectStudentInstructorMapping(Long mappingId);
    void deleteStudentInstructorMapping(Long mappingId);
}