package com.claude_in_action.claude_in_action.tarea;

import jakarta.validation.constraints.NotBlank;

/**
 * Datos que envía el cliente para actualizar una tarea.
 */
public record ActualizarTareaRequest(@NotBlank String titulo, boolean completada) {
}
