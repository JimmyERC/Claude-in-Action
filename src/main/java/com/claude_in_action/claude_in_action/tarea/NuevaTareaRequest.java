package com.claude_in_action.claude_in_action.tarea;

import jakarta.validation.constraints.NotBlank;

/**
 * Datos que envía el cliente para crear una tarea.
 */
public record NuevaTareaRequest(@NotBlank String titulo, boolean completada) {
}
