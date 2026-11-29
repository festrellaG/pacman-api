# Especificación: Pac-Man Mini API (Java 21)

## Objetivo
API REST stateless en memoria que simula el estado de una partida básica de Pac-Man.

## Modelo (Usar Java Records)
- `GameState(int x, int y, int score, int lives, String status)` -> status: "PLAYING", "GAME_OVER", "WON"

## Endpoints (`/api/pacman`)
1. `GET /status`: Devuelve el estado actual del juego.
2. `POST /move?direction={UP|DOWN|LEFT|RIGHT}`: 
   - Mueve a Pac-Man en un tablero de 10x10 (coordenadas 0 a 9).
   - Si choca con un borde (ej. x < 0), pierde 1 vida. Si vidas == 0, status pasa a "GAME_OVER".
   - Cada movimiento válido suma +10 puntos. Si llega a 100 puntos, status pasa a "WON".
3. `POST /reset`: Reinicia posición a (0,0), score 0, lives 3, status "PLAYING".

## Criterios de Aceptación (Tests JUnit 5)
- Validar incremento de puntaje al moverse dentro del tablero.
- Validar pérdida de vida al salir de los límites (0..9).
- Validar cambio a GAME_OVER cuando las vidas llegan a 0.