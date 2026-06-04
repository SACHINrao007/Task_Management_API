package com.transportmanagement.service;

import com.transportmanagement.dto.CreateTaskRequest;
import com.transportmanagement.dto.UpdateTaskRequest;
import com.transportmanagement.entity.Task;
import com.transportmanagement.entity.TaskStatus;
import com.transportmanagement.exception.TaskNotFoundException;
import com.transportmanagement.repository.TaskRepository;
import com.transportmanagement.service.impl.TaskServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TaskServiceImplTest {

    private TaskRepository repository;
    private TaskServiceImpl service;

    @BeforeEach
    void setup() {
        repository = mock(TaskRepository.class);
        service = new TaskServiceImpl(repository);
    }

    @Test
    void createTask_savesAndReturns() {
        CreateTaskRequest req = new CreateTaskRequest("T", "D", TaskStatus.PENDING, LocalDate.now().plusDays(2));

        when(repository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Task created = service.createTask(req);

        assertNotNull(created.getId());
        assertEquals("T", created.getTitle());
        verify(repository, times(1)).save(any(Task.class));
    }

    @Test
    void getTask_found() {
        Task t = Task.create("A", "", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        when(repository.findById(t.getId())).thenReturn(Optional.of(t));

        Task got = service.getTask(t.getId());
        assertEquals(t.getId(), got.getId());
    }

    @Test
    void getTask_notFound_throws() {
        when(repository.findById("missing")).thenReturn(Optional.empty());
        assertThrows(TaskNotFoundException.class, () -> service.getTask("missing"));
    }

    @Test
    void updateTask_partialUpdate() {
        Task t = Task.create("A", "desc", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        when(repository.findById(t.getId())).thenReturn(Optional.of(t));
        when(repository.save(any(Task.class))).thenAnswer(invocation -> invocation.getArgument(0));

        UpdateTaskRequest req = new UpdateTaskRequest("NewTitle", null, TaskStatus.DONE, null);

        Task updated = service.updateTask(t.getId(), req);

        assertEquals("NewTitle", updated.getTitle());
        assertEquals(TaskStatus.DONE, updated.getStatus());
        assertEquals("desc", updated.getDescription());
    }

    @Test
    void updateTask_notFound_throws() {
        when(repository.findById("id")).thenReturn(Optional.empty());
        UpdateTaskRequest req = new UpdateTaskRequest("x", null, null, null);
        assertThrows(TaskNotFoundException.class, () -> service.updateTask("id", req));
    }

    @Test
    void deleteTask_success() {
        Task t = Task.create("A", "d", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        when(repository.existsById(t.getId())).thenReturn(true);

        service.deleteTask(t.getId());

        verify(repository).delete(t.getId());
    }

    @Test
    void deleteTask_notFound_throws() {
        when(repository.existsById("x")).thenReturn(false);
        assertThrows(TaskNotFoundException.class, () -> service.deleteTask("x"));
    }

    @Test
    void getAllTasks_withAndWithoutStatus() {
        Task t1 = Task.create("A", "", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        Task t2 = Task.create("B", "", TaskStatus.DONE, LocalDate.now().plusDays(2));

        when(repository.findAll()).thenReturn(List.of(t1, t2));
        when(repository.findByStatus(TaskStatus.PENDING)).thenReturn(List.of(t1));

        List<Task> all = service.getAllTasks(null);
        assertThat(all).hasSize(2);

        List<Task> pending = service.getAllTasks(TaskStatus.PENDING);
        assertThat(pending).hasSize(1);
        assertEquals(TaskStatus.PENDING, pending.get(0).getStatus());
    }
}

