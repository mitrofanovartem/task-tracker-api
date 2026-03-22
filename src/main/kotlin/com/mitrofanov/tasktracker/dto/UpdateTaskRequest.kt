package com.mitrofanov.tasktracker.dto

import com.mitrofanov.tasktracker.entity.TaskStatus
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull

data class UpdateTaskRequest(
    @field:NotBlank(message = "Title must not be blank")
    val title: String,

    val description: String?,

    @field:NotNull(message = "Status must not be null")
    val status: TaskStatus
)