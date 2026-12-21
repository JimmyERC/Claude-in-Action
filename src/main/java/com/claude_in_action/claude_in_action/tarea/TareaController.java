package com.claude_in_action.claude_in_action.tarea;

import java.net.URI;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

	private final TareaService tareaService;

	public TareaController(TareaService tareaService) {
		this.tareaService = tareaService;
	}

	/** GET /api/tareas: devuelve todas las tareas. */
	@GetMapping
	public List<Tarea> listar() {
		return tareaService.listar();
	}

	/** GET /api/tareas/buscar?titulo=...: devuelve las tareas cuyo título contiene el texto (sin distinguir mayúsculas). */
	@GetMapping("/buscar")
	public List<Tarea> buscarPorTitulo(@RequestParam String titulo) {
		return tareaService.buscarPorTitulo(titulo);
	}

	/** POST /api/tareas: crea una tarea y responde 201 Created. */
	@PostMapping
	public ResponseEntity<Tarea> crear(@Valid @RequestBody NuevaTareaRequest request) {
		Tarea creada = tareaService.crear(request);
		return ResponseEntity.created(URI.create("/api/tareas/" + creada.id())).body(creada);
	}

	/** PUT /api/tareas/{id}: reemplaza los datos de una tarea; responde 404 si no existe. */
	@PutMapping("/{id}")
	public ResponseEntity<Tarea> actualizar(@PathVariable Long id, @Valid @RequestBody ActualizarTareaRequest request) {
		return ResponseEntity.of(tareaService.actualizar(id, request));
	}

	/** DELETE /api/tareas/{id}: elimina una tarea y responde 204 No Content; responde 404 si no existe. */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id) {
		return tareaService.eliminar(id)
				? ResponseEntity.noContent().build()
				: ResponseEntity.notFound().build();
	}
}
