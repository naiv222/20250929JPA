package edu.du.valid1.repository;

import edu.du.valid1.entity.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<MyUser, Long> { // <entity type, primary key type>
}
