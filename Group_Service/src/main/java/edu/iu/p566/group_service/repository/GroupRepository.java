package edu.iu.p566.group_service.repository;

import edu.iu.p566.group_service.model.Groups;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GroupRepository extends JpaRepository<Groups, Long> {
    List<Groups> findByInstructorId(Long instructorId);

}
