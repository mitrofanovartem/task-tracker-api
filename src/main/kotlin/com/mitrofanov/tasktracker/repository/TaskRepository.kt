package com.mitrofanov.tasktracker.repository

import com.mitrofanov.tasktracker.entity.Task
import com.mitrofanov.tasktracker.entity.TaskStatus
import org.springframework.data.jpa.repository.JpaRepository

interface TaskRepository : JpaRepository<Task, Long> {
    fun findByStatus(status: TaskStatus): List<Task>
}