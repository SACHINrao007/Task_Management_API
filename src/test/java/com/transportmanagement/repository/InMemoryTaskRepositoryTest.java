package com.transportmanagement.repository;

import com.transportmanagement.entity.Task;
import com.transportmanagement.entity.TaskStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryTaskRepositoryTest {

    private InMemoryTaskRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryTaskRepository();
    }

    @Test
    void saveAndFindById() {
        Task task = Task.create("Title", "Desc", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        repository.save(task);

        assertTrue(repository.findById(task.getId()).isPresent());
        assertEquals("Title", repository.findById(task.getId()).get().getTitle());
    }

    @Test
    void deleteAndExists() {
        Task task = Task.create("Title2", "Desc2", TaskStatus.PENDING, LocalDate.now().plusDays(2));
        repository.save(task);
        assertTrue(repository.existsById(task.getId()));

        repository.delete(task.getId());
        assertFalse(repository.existsById(task.getId()));
    }

    @Test
    void findAllSortedByDueDate() {
        Task t1 = Task.create("A", "", TaskStatus.PENDING, LocalDate.now().plusDays(5));
        Task t2 = Task.create("B", "", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        Task t3 = Task.create("C", "", TaskStatus.PENDING, LocalDate.now().plusDays(3));

        repository.save(t1);
        repository.save(t2);
        repository.save(t3);

        List<Task> all = repository.findAll();
        assertEquals(3, all.size());
        assertEquals(t2.getId(), all.get(0).getId()); // earliest due date first
    }

    @Test
    void findByStatus() {
        Task t1 = Task.create("A", "", TaskStatus.PENDING, LocalDate.now().plusDays(5));
        Task t2 = Task.create("B", "", TaskStatus.DONE, LocalDate.now().plusDays(1));
        Task t3 = Task.create("C", "", TaskStatus.PENDING, LocalDate.now().plusDays(3));

        repository.save(t1);
        repository.save(t2);
        repository.save(t3);

        List<Task> pending = repository.findByStatus(TaskStatus.PENDING);
        assertEquals(2, pending.size());
        assertTrue(pending.stream().allMatch(t -> t.getStatus() == TaskStatus.PENDING));
    }
}

