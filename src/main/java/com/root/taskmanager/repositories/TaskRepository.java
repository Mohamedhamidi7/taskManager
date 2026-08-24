package com.root.taskmanager.repositories;

import com.root.taskmanager.entities.Task;
import com.root.taskmanager.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Integer> {

    Optional<Task> findById(Integer id);

    List<Task> findAllByUser(User user);
    List<Task> findAllByUserAndCategories_Name(User user, String category);

    Optional<Task> findByIdAndUser(int id, User user);
}
