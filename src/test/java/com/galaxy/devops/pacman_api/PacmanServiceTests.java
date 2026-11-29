package com.galaxy.devops.pacman_api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PacmanServiceTests {
	private final PacmanService service = new PacmanService();

	@Test
	void validMovesUpdatePositionAndScore() {
		assertEquals(new GameState(1, 0, 10, 3, "PLAYING"), service.move(Direction.RIGHT));
		assertEquals(new GameState(1, 1, 20, 3, "PLAYING"), service.move(Direction.DOWN));
		assertEquals(new GameState(1, 0, 30, 3, "PLAYING"), service.move(Direction.UP));
		assertEquals(new GameState(0, 0, 40, 3, "PLAYING"), service.move(Direction.LEFT));
	}

	@Test
	void lowerBoundariesCostLivesWithoutMovingOrScoring() {
		assertEquals(new GameState(0, 0, 0, 2, "PLAYING"), service.move(Direction.UP));
		assertEquals(new GameState(0, 0, 0, 1, "PLAYING"), service.move(Direction.LEFT));
		assertEquals(new GameState(0, 0, 0, 0, "GAME_OVER"), service.move(Direction.UP));
		assertEquals(new GameState(0, 0, 0, 0, "GAME_OVER"), service.move(Direction.RIGHT));
	}

	@Test
	void upperBoundariesCostLivesWithoutMovingOrScoring() {
		for (int i = 0; i < 9; i++) {
			service.move(Direction.RIGHT);
		}
		assertEquals(new GameState(9, 0, 90, 2, "PLAYING"), service.move(Direction.RIGHT));

		service.reset();
		for (int i = 0; i < 9; i++) {
			service.move(Direction.DOWN);
		}
		assertEquals(new GameState(0, 9, 90, 2, "PLAYING"), service.move(Direction.DOWN));
	}

	@Test
	void reachingOneHundredWinsAndStopsFurtherMoves() {
		for (int i = 0; i < 9; i++) {
			service.move(Direction.RIGHT);
		}
		assertEquals(new GameState(9, 1, 100, 3, "WON"), service.move(Direction.DOWN));
		assertEquals(new GameState(9, 1, 100, 3, "WON"), service.move(Direction.RIGHT));
		assertEquals(new GameState(9, 1, 100, 3, "WON"), service.move(Direction.LEFT));
	}

	@Test
	void resetRestoresInitialState() {
		service.move(Direction.UP);
		service.move(Direction.RIGHT);
		assertEquals(new GameState(0, 0, 0, 3, "PLAYING"), service.reset());
		assertEquals(new GameState(0, 0, 0, 3, "PLAYING"), service.status());
	}
}
