package com.galaxy.devops.pacman_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pacman")
public class PacmanController {
	private final PacmanService service;

	public PacmanController(PacmanService service) {
		this.service = service;
	}

	@GetMapping("/status")
	public GameState status() {
		return service.status();
	}

	@PostMapping("/move")
	public GameState move(@RequestParam Direction direction) {
		return service.move(direction);
	}

	@PostMapping("/reset")
	public GameState reset() {
		return service.reset();
	}
}
