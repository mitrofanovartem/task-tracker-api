package com.mitrofanov.tasktracker.dto

import jakarta.validation.constraints.NotBlank

data class CreateTaskRequest(
    @field:NotBlank(message = "Заголовок не должен быть пустым")
    val title: String,

    val description: String?
)