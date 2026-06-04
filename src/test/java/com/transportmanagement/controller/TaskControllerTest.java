package com.transportmanagement.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.transportmanagement.dto.CreateTaskRequest;
import com.transportmanagement.dto.UpdateTaskRequest;
import com.transportmanagement.entity.Task;
import com.transportmanagement.entity.TaskStatus;
import com.transportmanagement.exception.TaskNotFoundException;
import com.transportmanagement.service.TaskService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = TaskController.class)
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService service;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void createTask_success() throws Exception {
        CreateTaskRequest req = new CreateTaskRequest("Title", "Desc", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        Task created = Task.create(req.title(), req.description(), req.status(), req.dueDate());

        when(service.createTask(any(CreateTaskRequest.class))).thenReturn(created);

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(created.getId()));
    }

    @Test
    void createTask_validationError() throws Exception {
        // Missing title and dueDate in request -> validation should fail
        String body = "{ \"description\": \"d\" }";

        mockMvc.perform(post("/tasks")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getTask_found() throws Exception {
        Task t = Task.create("A", "D", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        when(service.getTask(t.getId())).thenReturn(t);

        mockMvc.perform(get("/tasks/{id}", t.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(t.getId()));
    }

    @Test
    void getTask_notFound() throws Exception {
        when(service.getTask("x")).thenThrow(new TaskNotFoundException("not found"));

        mockMvc.perform(get("/tasks/{id}", "x"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateTask_success() throws Exception {
        Task existing = Task.create("A", "D", TaskStatus.PENDING, LocalDate.now().plusDays(1));
        UpdateTaskRequest req = new UpdateTaskRequest("New", null, TaskStatus.IN_PROGRESS, null);
        Task updated = existing;
        updated.setTitle(req.title());
        updated.setStatus(req.status());

        when(service.updateTask(eq(existing.getId()), any(UpdateTaskRequest.class))).thenReturn(updated);

        mockMvc.perform(put("/tasks/{id}", existing.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("New"))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
    }

    @Test
    void deleteTask_success() throws Exception {
        Mockito.doNothing().when(service).deleteTask("id");

        mockMvc.perform(delete("/tasks/{id}", "id"))
                .andExpect(status().isNoContent());
    }

    @Test
    void getAll_withStatus() throws Exception {
        Task t = Task.create("A", "D", TaskStatus.DONE, LocalDate.now().plusDays(1));
        when(service.getAllTasks(TaskStatus.DONE)).thenReturn(java.util.List.of(t));

        mockMvc.perform(get("/tasks").param("status", "DONE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(t.getId()));
    }
}

