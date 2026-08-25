package com.root.taskmanager.repositories;

import com.root.taskmanager.entities.Category;
import com.root.taskmanager.entities.Task;
import com.root.taskmanager.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    boolean existsByNameAndUser(String name, User user);
    Optional<Category> findByNameAndUser(String name, User user);
    List<Category> findAllByUser(User user);
    Optional<Category> findByIdAndUser(int id, User user);
}
