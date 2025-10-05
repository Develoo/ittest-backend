package com.example.demo.controller;


import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/*@RestController
@RequestMapping("/api/tasks")*/

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:4200")
public class TaskController {

    private final TaskRepository taskRepository;

    private final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Ajouter une nouvelle task
    @PostMapping
    public Task addTask(@RequestBody Task task) {
        return taskRepository.save(task);
    }

    @GetMapping("/all")
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Récupérer une tâche par ID
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable String id) {
        return taskRepository.findById(id)
                .map(task -> ResponseEntity.ok(task))
                .orElse(ResponseEntity.notFound().build());
    }



    // Supprimer une tâche par ID
    @DeleteMapping("/{id}")
    public String deleteTaskById(@PathVariable String id) {
        if (!taskRepository.existsById(id)) {
            return "Task with id " + id + " not found.";
        }
        taskRepository.deleteById(id);
        return "Task with id " + id + " has been deleted.";
    }


    // Mettre à jour une tâche par ID
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable String id, @RequestBody Task taskDetails) {
        Optional<Task> optionalTask = taskRepository.findById(id);
        if (!optionalTask.isPresent()) {
            throw new RuntimeException("Task with id " + id + " not found");
        }

        Task task = optionalTask.get();
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setStatus(taskDetails.getStatus());
        task.setPriority(taskDetails.getPriority());
        task.setDueDate(taskDetails.getDueDate());

        return taskRepository.save(task);
    }

    // Filtrer les tâches par status
    @GetMapping("/status/{status}")
    public List<Task> getTasksByStatus(@PathVariable String status) {
        return taskRepository.findByStatus(status);
    }

    // Filtrer les tâches par priority
    @GetMapping("/priority/{priority}")
    public List<Task> getTasksByPriority(@PathVariable int priority) {
        return taskRepository.findByPriority(priority);
    }


    @GetMapping("/dueDate/{date}")
    public List<Task> getTasksByDueDate(@PathVariable @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate date) {
        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.atTime(LocalTime.MAX);

        return taskRepository.findByDueDateBetween(startOfDay, endOfDay);
    }


    // Filtrer par dueDate après une date
    @GetMapping("/dueDateAfter/{date}")
    public List<Task> getTasksByDueDateAfter(@PathVariable String date) throws ParseException {
        Date parsedDate = dateFormat.parse(date);
        return taskRepository.findByDueDateAfter(parsedDate);
    }

    // Filtrer par dueDate avant une date
    @GetMapping("/dueDateBefore/{date}")
    public List<Task> getTasksByDueDateBefore(@PathVariable String date) throws ParseException {
        Date parsedDate = dateFormat.parse(date);
        return taskRepository.findByDueDateBefore(parsedDate);
    }

    @GetMapping("/filter")
    public List<Task> filterTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) Integer priority,
            @RequestParam(required = false) String dueDate
    ) throws ParseException {

        List<Task> tasks = taskRepository.findAll();

        if (status != null) {
            tasks = tasks.stream()
                    .filter(t -> status.equals(t.getStatus()))
                    .toList();
        }

        if (priority != null) {
            tasks = tasks.stream()
                    .filter(t -> priority.equals(t.getPriority()))
                    .toList();
        }

        if (dueDate != null) {
            LocalDate parsedDate = LocalDate.parse(dueDate); // "2025-10-09"
            tasks = tasks.stream()
                    .filter(t -> t.getDueDate().toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate()
                            .isEqual(parsedDate))
                    .toList();
        }


        return tasks;
    }

    // Filtrer par title insensible à la casse
    @GetMapping("/title")
    public List<Task> getTasksByTitle(@RequestParam String title) {
        return taskRepository.findByTitleIgnoreCase(title);
    }

    // Filtrer par description insensible à la casse
    @GetMapping("/description")
    public List<Task> getTasksByDescription(@RequestParam String description) {
        return taskRepository.findByDescriptionIgnoreCase(description);
    }

}
