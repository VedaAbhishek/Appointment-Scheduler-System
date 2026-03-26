package edu.iu.p566.notification_service.repository;

import edu.iu.p566.notification_service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

