package ut4POO.game;

import pio.daw.catalog.game.*;
import pio.daw.catalog.game.GameUtil.GameOptions;

public class Game {
	
	public static void main(String[] args) {
		try {
			System.out.println("Gana jugador: "+GameUtil.rockPaperScissors(GameOptions.scissors, GameOptions.paper));
		} catch (GameException e) {
			
			e.printStackTrace();
		}
	}
}
