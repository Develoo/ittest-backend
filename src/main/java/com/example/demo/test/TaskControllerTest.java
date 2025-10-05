package com.example.demo.test;


import com.example.demo.model.Task;
import com.example.demo.repository.TaskRepository;

public class TaskControllerTest {

/*
    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskController taskController;

    private Task sampleTask;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        sampleTask = new Task();
        sampleTask.setId("1");
        sampleTask.setTitle("Test Task");
        sampleTask.setDescription("Description");
        sampleTask.setStatus("TODO");
        sampleTask.setPriority(1);
        sampleTask.setDueDate(new Date());
    }

    @Test
    void testAddTask() {
        when(taskRepository.save(any(Task.class))).thenReturn(sampleTask);

        Task created = taskController.addTask(sampleTask);
        assertThat(created.getTitle()).isEqualTo("Test Task");
        verify(taskRepository, times(1)).save(sampleTask);
    }

    @Test
    void testGetAllTasks() {
        when(taskRepository.findAll()).thenReturn(Arrays.asList(sampleTask));

        List<Task> tasks = taskController.getAllTasks();
        assertThat(tasks).hasSize(1);
        assertThat(tasks.get(0).getTitle()).isEqualTo("Test Task");
    }

    @Test
    void testGetTaskById_Found() {
        when(taskRepository.findById("1")).thenReturn(Optional.of(sampleTask));

        ResponseEntity<Task> response = taskController.getTaskById("1");
        assertThat(response.getStatusCodeValue()).isEqualTo(200);
        assertThat(response.getBody().getId()).isEqualTo("1");
    }

    @Test
    void testGetTaskById_NotFound() {
        when(taskRepository.findById("2")).thenReturn(Optional.empty());

        ResponseEntity<Task> response = taskController.getTaskById("2");
        assertThat(response.getStatusCodeValue()).isEqualTo(404);
    }

    @Test
    void testDeleteTaskById_Found() {
        when(taskRepository.existsById("1")).thenReturn(true);
        doNothing().when(taskRepository).deleteById("1");

        String result = taskController.deleteTaskById("1");
        assertThat(result).contains("has been deleted");
        verify(taskRepository, times(1)).deleteById("1");
    }

    @Test
    void testDeleteTaskById_NotFound() {
        when(taskRepository.existsById("2")).thenReturn(false);

        String result = taskController.deleteTaskById("2");
        assertThat(result).contains("not found");
    }

    @Test
    void testUpdateTask() {
        when(taskRepository.findById("1")).thenReturn(Optional.of(sampleTask));
        when(taskRepository.save(any(Task.class))).thenReturn(sampleTask);

        Task updatedTask = new Task();
        updatedTask.setTitle("Updated");
        updatedTask.setDescription("Updated Desc");
        updatedTask.setStatus("DONE");
        updatedTask.setPriority(2);
        updatedTask.setDueDate(new Date());

        Task result = taskController.updateTask("1", updatedTask);
        assertThat(result.getTitle()).isEqualTo("Updated");
        verify(taskRepository, times(1)).save(sampleTask);
    }

    @Test
    void testFilterTasks_ByStatus() throws Exception {
        when(taskRepository.findAll()).thenReturn(Arrays.asList(sampleTask));

        List<Task> filtered = taskController.filterTasks("TODO", null, null);
        assertThat(filtered).hasSize(1);
        assertThat(filtered.get(0).getStatus()).isEqualTo("TODO");
    }*/
}
