package com.galaxy.devops.pacman_api;

import org.springframework.stereotype.Service;

@Service
public class PacmanService {
	private GameState state = new GameState(0, 0, 0, 3, "PLAYING");

	public synchronized GameState status() {
		return state;
	}

	public synchronized GameState move(Direction direction) {
		if (!state.status().equals("PLAYING")) {
			return state;
		}

		int x = state.x();
		int y = state.y();
		switch (direction) {
			case UP -> y--;
			case DOWN -> y++;
			case LEFT -> x--;
			case RIGHT -> x++;
		}

		if (x < 0 || x > 9 || y < 0 || y > 9) {
			int lives = state.lives() - 1;
			state = new GameState(state.x(), state.y(), state.score(), lives,
					lives == 0 ? "GAME_OVER" : "PLAYING");
		} else {
			int score = state.score() + 10;
			state = new GameState(x, y, score, state.lives(), score == 100 ? "WON" : "PLAYING");
		}
		return state;
	}

	public synchronized GameState reset() {
		state = new GameState(0, 0, 0, 3, "PLAYING");
		return state;
	}
}
