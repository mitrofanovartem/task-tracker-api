package com.mitrofanov.tasktracker.service

import com.mitrofanov.tasktracker.dto.CreateTaskRequest
import com.mitrofanov.tasktracker.dto.TaskResponse
import com.mitrofanov.tasktracker.dto.UpdateTaskRequest
import com.mitrofanov.tasktracker.entity.Task
import com.mitrofanov.tasktracker.entity.TaskStatus
import com.mitrofanov.tasktracker.exception.TaskNotFoundException
import com.mitrofanov.tasktracker.repository.TaskRepository
import org.springframework.stereotype.Service
import java.time.LocalDateTime

@Service
class TaskService(
    private val taskRepository: TaskRepository
) {

    fun create(request: CreateTaskRequest): TaskResponse {
        val task = Task(
            title = request.title,
            description = request.description
        )

        val savedTask = taskRepository.save(task)
        return toResponse(savedTask)
    }

    fun getAll(status: TaskStatus?): List<TaskResponse> {
        val tasks = if (status != null) {
            taskRepository.findByStatus(status)
        } else {
            taskRepository.findAll()
        }

        return tasks.map { toResponse(it) }
    }

    fun getById(id: Long): TaskResponse {
        val task = taskRepository.findById(id)
            .orElseThrow { TaskNotFoundException("Task with id=$id not found") }

        return toResponse(task)
    }

    fun update(id: Long, request: UpdateTaskRequest): TaskResponse {
        val task = taskRepository.findById(id)
            .orElseThrow { TaskNotFoundException("Task with id=$id not found") }

        task.title = request.title
        task.description = request.description
        task.status = request.status
        task.updatedAt = LocalDateTime.now()

        val updatedTask = taskRepository.save(task)
        return toResponse(updatedTask)
    }

    fun delete(id: Long) {
        if (!taskRepository.existsById(id)) {
            throw TaskNotFoundException("Task with id=$id not found")
        }
        taskRepository.deleteById(id)
    }

    private fun toResponse(task: Task): TaskResponse {
        return TaskResponse(
            id = task.id!!,
            title = task.title,
            description = task.description,
            status = task.status,
            createdAt = task.createdAt,
            updatedAt = task.updatedAt
        )
    }
}