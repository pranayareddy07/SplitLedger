package com.splitledger.splitledger.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.splitledger.splitledger.entity.User;

public interface UserRepository extends JpaRepository<User,Long>{

}