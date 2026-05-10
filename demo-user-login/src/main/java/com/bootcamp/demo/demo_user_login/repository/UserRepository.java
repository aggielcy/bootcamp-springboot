package com.bootcamp.demo.demo_user_login.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bootcamp.demo.demo_user_login.entity.UserEntity;


@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
  // findAll, findById, save, saveAll, deleteAll, deleteById

  // ! Hibernate generate the below SQL 
  // SQL: select * from users where username = ?
  // JPA method Return Type -> List<UserEntity> or Optional<UserEntity>
  Optional<UserEntity> findByUsername(String username);

  boolean existsByUsername(String username);
}