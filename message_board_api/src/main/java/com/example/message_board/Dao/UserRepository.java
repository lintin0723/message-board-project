package com.example.message_board.Dao;

import com.example.message_board.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findUserById(Integer id);
    // JpaRepository 已經內建 findById(Integer id)，它會回傳 Optional<User>，更安全。
}
