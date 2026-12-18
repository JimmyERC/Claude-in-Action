package com.claude_in_action.claude_in_action.tarea;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

/**
 * Guarda las tareas en memoria (se pierden al reiniciar la aplicación).
 */
@Service
public class TareaService {

	private final Map<Long, Tarea> tareas = new ConcurrentHashMap<>();
	private final AtomicLong secuencia = new AtomicLong();

	public List<Tarea> listar() {
		return tareas.values().stream()
				.sorted((a, b) -> a.id().compareTo(b.id()))
				.toList();
	}

	public List<Tarea> buscarPorTitulo(String titulo) {
		String texto = titulo.toLowerCase();
		return listar().stream()
				.filter(t -> t.titulo().toLowerCase().contains(texto))
				.toList();
	}

	public Tarea crear(NuevaTareaRequest request) {
		Tarea tarea = new Tarea(secuencia.incrementAndGet(), request.titulo(), request.completada());
		tareas.put(tarea.id(), tarea);
		return tarea;
	}
}
