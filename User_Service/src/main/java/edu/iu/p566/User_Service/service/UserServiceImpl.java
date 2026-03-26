package edu.iu.p566.User_Service.service;

import java.util.List;
import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import edu.iu.p566.User_Service.entity.StudentInstructor;
import edu.iu.p566.User_Service.entity.TAInstructor;
import edu.iu.p566.User_Service.entity.User;
import edu.iu.p566.User_Service.repository.StudentInstructorRepository;
import edu.iu.p566.User_Service.repository.TAInstructorRepository;
import edu.iu.p566.User_Service.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final TAInstructorRepository taInstructorRepository;
    private final StudentInstructorRepository studentInstructorRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, TAInstructorRepository taInstructorRepository,
            StudentInstructorRepository studentInstructorRepository) {
        this.userRepository = userRepository;
        this.taInstructorRepository = taInstructorRepository;
        this.studentInstructorRepository = studentInstructorRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public User createUser(User user, String rawPassword) {

        String hashed = passwordEncoder.encode(rawPassword);
        user.setPasswordHash(hashed);
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public Optional<List<User>> findByProfessors() {
        return Optional.ofNullable(userRepository.findByRoleId(1));
    }

    @Override
    public List<User> getPendingUsers() {
        return userRepository.findBySignupStatus("pending");
    }

    @Override
    public List<User> getPendingUsersByRole(int roleId) {
        return userRepository.findBySignupStatusAndRole_RoleId("pending", roleId);
    }

    @Override
    public User approveUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        user.setSignupStatus("approved");
        return userRepository.save(user);
    }
    public User getTAAssignedInstructor(Long taId) {

        TAInstructor mapping = taInstructorRepository.findByTaId(taId)
                .orElseThrow(() -> new RuntimeException(
                "No instructor assigned to TA with ID: " + taId +
                ". Please contact administrator."
        ));

        return userRepository.findById(mapping.getInstructorId())
                .orElseThrow(() -> new RuntimeException(
                "Instructor with ID " + mapping.getInstructorId() + " not found"
        ));
    }

    @Override
    public StudentInstructor createStudentInstructorMapping(Long studentId, Long instructorId) {
        userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId));

        userRepository.findById(instructorId)
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + instructorId));

        if (studentInstructorRepository.existsByStudentIdAndInstructorId(studentId, instructorId)) {
            throw new RuntimeException("Mapping already exists for student " + studentId +
                " and instructor " + instructorId);
        }

        StudentInstructor mapping = new StudentInstructor();
        mapping.setStudentId(studentId);
        mapping.setInstructorId(instructorId);
        mapping.setStatus("pending");

        return studentInstructorRepository.save(mapping);
    }

    @Override
    public List<StudentInstructor> getPendingStudentInstructorMappings() {
        return studentInstructorRepository.findByStatus("pending");
    }

    @Override
    public List<StudentInstructor> getStudentInstructorMappingsByInstructor(Long instructorId) {
        return studentInstructorRepository.findByInstructorId(instructorId);
    }

    @Override
    public List<StudentInstructor> getStudentInstructorMappingsByStudent(Long studentId) {
        return studentInstructorRepository.findByStudentId(studentId);
    }

    @Override
    public StudentInstructor approveStudentInstructorMapping(Long mappingId) {
        StudentInstructor mapping = studentInstructorRepository.findById(mappingId)
                .orElseThrow(() -> new RuntimeException("Mapping not found with id: " + mappingId));

        mapping.setStatus("approved");
        return studentInstructorRepository.save(mapping);
    }

    @Override
    public StudentInstructor rejectStudentInstructorMapping(Long mappingId) {
        StudentInstructor mapping = studentInstructorRepository.findById(mappingId)
                .orElseThrow(() -> new RuntimeException("Mapping not found with id: " + mappingId));

        mapping.setStatus("rejected");
        return studentInstructorRepository.save(mapping);
    }

    @Override
    public void deleteStudentInstructorMapping(Long mappingId) {
        if (!studentInstructorRepository.existsById(mappingId)) {
            throw new RuntimeException("Mapping not found with id: " + mappingId);
        }
        studentInstructorRepository.deleteById(mappingId);
    }

    @Override
    public User rejectUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));
        user.setSignupStatus("rejected");
        return userRepository.save(user);
    }

}
