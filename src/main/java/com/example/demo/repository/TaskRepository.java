package com.example.demo.repository;

import com.example.demo.model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public interface TaskRepository extends MongoRepository<Task, String> {

    // Rechercher les tâches par status
    List<Task> findByStatus(String status);

    // Rechercher les tâches par priority
    List<Task> findByPriority(int priority);


    @Query("SELECT t FROM Task t WHERE FUNCTION('DATE', t.dueDate) = date")
    List<Task> findByDueDate(@Param("date") Date date);


    List<Task> findByDueDateBetween(LocalDateTime start, LocalDateTime end);


    // Optionnel : filtrer par date après une certaine date
    List<Task> findByDueDateAfter(Date date);

    // Optionnel : filtrer par date avant une certaine date
    List<Task> findByDueDateBefore(Date date);


    List<Task> findByStatusAndPriorityAndDueDate(String status, int priority, Date dueDate);

    // Filtrer par title insensible à la casse
    @Query("{ 'title': { $regex: ?0, $options: 'i' } }")
    List<Task> findByTitleIgnoreCase(String title);

    // Filtrer par description insensible à la casse
    @Query("{ 'description': { $regex: ?0, $options: 'i' } }")
    List<Task> findByDescriptionIgnoreCase(String description);
}
