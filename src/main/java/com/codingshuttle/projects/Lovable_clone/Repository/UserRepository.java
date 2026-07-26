package com.codingshuttle.projects.Lovable_clone.Repository;

import com.codingshuttle.projects.Lovable_clone.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
