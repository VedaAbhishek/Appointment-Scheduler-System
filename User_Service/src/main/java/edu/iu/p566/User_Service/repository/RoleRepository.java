package edu.iu.p566.User_Service.repository;

import edu.iu.p566.User_Service.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> { }
