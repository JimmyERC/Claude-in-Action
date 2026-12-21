package com.claude_in_action.claude_in_action.tarea;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TareaController.class)
class TareaControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private TareaService tareaService;

	@Test
	void listarDevuelveTodasLasTareas() throws Exception {
		when(tareaService.listar()).thenReturn(List.of(
				new Tarea(1L, "Estudiar Claude Code", false),
				new Tarea(2L, "Hacer el test", true)));

		mockMvc.perform(get("/api/tareas"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].titulo").value("Estudiar Claude Code"))
				.andExpect(jsonPath("$[1].completada").value(true));
	}

	@Test
	void crearDevuelve201ConLaTareaCreada() throws Exception {
		when(tareaService.crear(any())).thenReturn(new Tarea(1L, "Nueva tarea", false));

		mockMvc.perform(post("/api/tareas")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"titulo\": \"Nueva tarea\", \"completada\": false}"))
				.andExpect(status().isCreated())
				.andExpect(header().string("Location", "/api/tareas/1"))
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.titulo").value("Nueva tarea"));
	}

	@Test
	void crearSinTituloDevuelve400() throws Exception {
		mockMvc.perform(post("/api/tareas")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"titulo\": \"\"}"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void actualizarDevuelve200ConLaTareaActualizada() throws Exception {
		when(tareaService.actualizar(1L, new ActualizarTareaRequest("Tarea editada", true)))
				.thenReturn(Optional.of(new Tarea(1L, "Tarea editada", true)));

		mockMvc.perform(put("/api/tareas/1")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"titulo\": \"Tarea editada\", \"completada\": true}"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(1))
				.andExpect(jsonPath("$.titulo").value("Tarea editada"))
				.andExpect(jsonPath("$.completada").value(true));
	}

	@Test
	void actualizarTareaInexistenteDevuelve404() throws Exception {
		when(tareaService.actualizar(99L, new ActualizarTareaRequest("Tarea editada", true)))
				.thenReturn(Optional.empty());

		mockMvc.perform(put("/api/tareas/99")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"titulo\": \"Tarea editada\", \"completada\": true}"))
				.andExpect(status().isNotFound());
	}

	@Test
	void actualizarSinTituloDevuelve400() throws Exception {
		mockMvc.perform(put("/api/tareas/1")
				.contentType(MediaType.APPLICATION_JSON)
				.content("{\"titulo\": \"\", \"completada\": true}"))
				.andExpect(status().isBadRequest());

		verifyNoInteractions(tareaService);
	}

	@Test
	void eliminarDevuelve204SinCuerpo() throws Exception {
		when(tareaService.eliminar(1L)).thenReturn(true);

		mockMvc.perform(delete("/api/tareas/1"))
				.andExpect(status().isNoContent())
				.andExpect(content().string(""));
	}

	@Test
	void eliminarTareaInexistenteDevuelve404() throws Exception {
		when(tareaService.eliminar(99L)).thenReturn(false);

		mockMvc.perform(delete("/api/tareas/99"))
				.andExpect(status().isNotFound());
	}
}
