package com.galaxy.devops.pacman_api;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class PacmanControllerTests {
	private MockMvc mvc;

	@BeforeEach
	void setUp() {
		mvc = MockMvcBuilders.standaloneSetup(new PacmanController(new PacmanService())).build();
	}

	@Test
	void endpointsExposeAndResetTheGame() throws Exception {
		mvc.perform(get("/api/pacman/status"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.x").value(0))
				.andExpect(jsonPath("$.y").value(0))
				.andExpect(jsonPath("$.score").value(0))
				.andExpect(jsonPath("$.lives").value(3))
				.andExpect(jsonPath("$.status").value("PLAYING"));

		mvc.perform(post("/api/pacman/move").param("direction", "RIGHT"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.x").value(1))
				.andExpect(jsonPath("$.score").value(10));

		mvc.perform(get("/api/pacman/status"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.x").value(1))
				.andExpect(jsonPath("$.score").value(10));

		mvc.perform(post("/api/pacman/reset"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.x").value(0))
				.andExpect(jsonPath("$.y").value(0))
				.andExpect(jsonPath("$.score").value(0))
				.andExpect(jsonPath("$.lives").value(3))
				.andExpect(jsonPath("$.status").value("PLAYING"));
	}

	@Test
	void invalidOrMissingDirectionReturnsBadRequestWithoutChangingState() throws Exception {
		mvc.perform(post("/api/pacman/move").param("direction", "INVALID"))
				.andExpect(status().isBadRequest());
		mvc.perform(post("/api/pacman/move"))
				.andExpect(status().isBadRequest());
		mvc.perform(get("/api/pacman/status"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.score").value(0))
				.andExpect(jsonPath("$.lives").value(3));
	}
}
