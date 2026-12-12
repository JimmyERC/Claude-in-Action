package com.claude_in_action.claude_in_action.tarea;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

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
}
