package edu.iu.p566.notification_service.repository;

import edu.iu.p566.notification_service.model.GroupMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GroupMemberRepository extends JpaRepository<GroupMember, Long> {

    // NOTE: must use Long here, NOT Integer, to avoid your previous error
    List<GroupMember> findByGroupId(Long groupId);
}


