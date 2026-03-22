package com.mitrofanov.tasktracker.controller

import com.mitrofanov.tasktracker.dto.CreateTaskRequest
import com.mitrofanov.tasktracker.dto.TaskResponse
import com.mitrofanov.tasktracker.dto.UpdateTaskRequest
import com.mitrofanov.tasktracker.entity.TaskStatus
import com.mitrofanov.tasktracker.service.TaskService
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/tasks")
class TaskController(
    private val taskService: TaskService
) {

    @PostMapping
    fun create(@Valid @RequestBody request: CreateTaskRequest): TaskResponse {
        return taskService.create(request)
    }

    @GetMapping
    fun getAll(@RequestParam(required = false) status: TaskStatus?): List<TaskResponse> {
        return taskService.getAll(status)
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Long): TaskResponse {
        return taskService.getById(id)
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @Valid @RequestBody request: UpdateTaskRequest
    ): TaskResponse {
        return taskService.update(id, request)
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long) {
        taskService.delete(id)
    }
}