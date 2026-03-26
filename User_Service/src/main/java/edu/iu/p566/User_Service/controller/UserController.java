package edu.iu.p566.User_Service.controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import edu.iu.p566.User_Service.dto.StudentInstructorMappingRequest;
import edu.iu.p566.User_Service.entity.Role;
import edu.iu.p566.User_Service.entity.StudentInstructor;
import edu.iu.p566.User_Service.entity.User;
import edu.iu.p566.User_Service.repository.RoleRepository;
import edu.iu.p566.User_Service.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Autowired
    private RoleRepository roleRepository;

    @GetMapping("/")
    public String index(){ return "User Service running"; }

    @GetMapping("/getusers")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        System.out.println("Found users: " + users.size());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/getProfessors")
    public ResponseEntity<Optional<List<User>>> getProfessors() {
        try {
            Optional<List<User>> users = userService.findByProfessors();
            return ResponseEntity.ok(users);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // create field in JSON
    // example:
    // {
    //   "email":"a@b.com",
    //   "firstName":"John",
    //   "lastName":"Doe",
    //   "role": {"roleId": 3},
    //   "password": "secret123"
    // }
    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody UserInput input) {
        // validate role exists
        Role r = roleRepository.findById(input.roleId)
                .orElseThrow(() -> new RuntimeException("Invalid role id: " + input.roleId));

        User u = new User();
        u.setEmail(input.email);
        u.setFirstName(input.firstName);
        u.setLastName(input.lastName);
        u.setRole(r);

        User saved = userService.createUser(u, input.password);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/admin/pending-users")
    public List<User> getPendingUsers(@RequestParam(required = false) Integer role) {
        if (role != null) {
            return userService.getPendingUsersByRole(role);
        } else {
            return userService.getPendingUsers();
        }
    }

    @PostMapping("/admin/approve-user/{id}")
    public ResponseEntity<User> approveUser(@PathVariable Long id) {
        try {
            User approvedUser = userService.approveUser(id);
            return ResponseEntity.ok(approvedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/ta/{taId}/assigned-instructor")
    public ResponseEntity<User> getTAAssignedInstructor(@PathVariable Long taId) {
        log.info("GET /api/users/ta/{}/assigned-instructor - Fetching assigned instructor for TA", taId);

        try {
            User assignedInstructor = userService.getTAAssignedInstructor(taId);
            log.info("Successfully fetched instructor {} for TA {}",
                    assignedInstructor.getUserId(), taId);
            return ResponseEntity.ok(assignedInstructor);
        } catch (RuntimeException e) {
            log.error("Error fetching assigned instructor for TA {}: {}", taId, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/student-instructor-mapping")
    public ResponseEntity<?> createStudentInstructorMapping(@RequestBody StudentInstructorMappingRequest request) {
        try {
            StudentInstructor mapping = userService.createStudentInstructorMapping(
                    request.getStudentId(),
                    request.getInstructorId()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(mapping);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/admin/pending-student-instructor-mappings")
    public ResponseEntity<List<StudentInstructor>> getPendingStudentInstructorMappings() {
        log.info("GET /api/users/admin/pending-student-instructor-mappings - Fetching pending mappings");
        List<StudentInstructor> pendingMappings = userService.getPendingStudentInstructorMappings();
        log.info("Found {} pending student-instructor mappings", pendingMappings.size());
        return ResponseEntity.ok(pendingMappings);
    }

    @GetMapping("/instructor/{instructorId}/student-mappings")
    public ResponseEntity<List<StudentInstructor>> getStudentMappingsByInstructor(@PathVariable Long instructorId) {
        log.info("GET /api/users/instructor/{}/student-mappings - Fetching student mappings for instructor", instructorId);

        try {
            List<StudentInstructor> mappings = userService.getStudentInstructorMappingsByInstructor(instructorId);
            log.info("Found {} student mappings for instructor {}", mappings.size(), instructorId);
            return ResponseEntity.ok(mappings);
        } catch (RuntimeException e) {
            log.error("Error fetching student mappings for instructor {}: {}", instructorId, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/student/{studentId}/instructor-mappings")
    public ResponseEntity<List<StudentInstructor>> getInstructorMappingsByStudent(@PathVariable Long studentId) {
        log.info("GET /api/users/student/{}/instructor-mappings - Fetching instructor mappings for student", studentId);

        try {
            List<StudentInstructor> mappings = userService.getStudentInstructorMappingsByStudent(studentId);
            log.info("Found {} instructor mappings for student {}", mappings.size(), studentId);
            return ResponseEntity.ok(mappings);
        } catch (RuntimeException e) {
            log.error("Error fetching instructor mappings for student {}: {}", studentId, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/admin/approve-student-instructor-mapping/{mappingId}")
    public ResponseEntity<?> approveStudentInstructorMapping(@PathVariable Long mappingId) {
        log.info("POST /api/users/admin/approve-student-instructor-mapping/{} - Approving mapping", mappingId);

        try {
            StudentInstructor approvedMapping = userService.approveStudentInstructorMapping(mappingId);
            log.info("Successfully approved student-instructor mapping {}", mappingId);
            return ResponseEntity.ok(approvedMapping);
        } catch (RuntimeException e) {
            log.error("Error approving student-instructor mapping {}: {}", mappingId, e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/admin/reject-student-instructor-mapping/{mappingId}")
    public ResponseEntity<?> rejectStudentInstructorMapping(@PathVariable Long mappingId) {
        log.info("POST /api/users/admin/reject-student-instructor-mapping/{} - Rejecting mapping", mappingId);

        try {
            StudentInstructor rejectedMapping = userService.rejectStudentInstructorMapping(mappingId);
            log.info("Successfully rejected student-instructor mapping {}", mappingId);
            return ResponseEntity.ok(rejectedMapping);
        } catch (RuntimeException e) {
            log.error("Error rejecting student-instructor mapping {}: {}", mappingId, e.getMessage());
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/admin/reject-user/{id}")
    public ResponseEntity<User> rejectUser(@PathVariable Long id) {
        try {
            User rejectedUser = userService.rejectUser(id); // add this method in UserService
            return ResponseEntity.ok(rejectedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/student-instructor-mapping/{mappingId}")
    public ResponseEntity<Void> deleteStudentInstructorMapping(@PathVariable Long mappingId) {
        log.info("DELETE /api/users/student-instructor-mapping/{} - Deleting mapping", mappingId);

        try {
            userService.deleteStudentInstructorMapping(mappingId);
            log.info("Successfully deleted student-instructor mapping {}", mappingId);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            log.error("Error deleting student-instructor mapping {}: {}", mappingId, e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    public static class UserInput {
        public String email;
        public String password;
        public String firstName;
        public String lastName;
        public Integer roleId;
    }
}
