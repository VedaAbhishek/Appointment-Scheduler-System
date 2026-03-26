package edu.iu.p566.group_service.controller;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

import edu.iu.p566.group_service.model.Groups;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.iu.p566.group_service.model.GroupAppointment;
import edu.iu.p566.group_service.services.GroupService;

@RestController
@RequestMapping("/api/groups")
public class GroupController {

    @Autowired
    private GroupService groupService;


    @GetMapping()
    public ResponseEntity<List<Groups>> index() {
        List<Groups> groups = groupService.getAllGroups();
        return ResponseEntity.ok(groups);
    }

    @GetMapping("/getgroups")
    public ResponseEntity<List<Groups>> getAllGroups() {
        List<Groups> groups = groupService.getAllGroups();
        System.out.println("Found groups: " + groups.size());
        return ResponseEntity.ok(groups);
    }

    @GetMapping("/{groupId}")
    public ResponseEntity<Groups> getGroupById(@PathVariable Long groupId) {
        try {
            Groups group = groupService.getGroupById(groupId);
            return ResponseEntity.ok(group);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<List<Groups>> getGroupsByInstructor(@PathVariable Long instructorId) {
        List<Groups> groups = groupService.getGroupsByInstructor(instructorId);
        return ResponseEntity.ok(groups);
    }

    @GetMapping("/by-instructor/{instructorId}")
    public ResponseEntity<List<Groups>> getGroupsByInstructorAlt(@PathVariable Long instructorId) {
        List<Groups> groups = groupService.getGroupsByInstructor(instructorId);
        return ResponseEntity.ok(groups);
    }

    @PostMapping
    public ResponseEntity<?> createGroup(@RequestBody Groups group) {
        try {
            Groups saved = groupService.createGroup(group);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (DataIntegrityViolationException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Validation failed");
            error.put("message", "Group name is required and cannot be empty");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }

    @DeleteMapping("/{groupId}")
    public ResponseEntity<Groups> deleteGroup(@PathVariable Long groupId) {
        try {
            Groups group = groupService.deleteGroup(groupId);
            return ResponseEntity.ok(group);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}