package ut4POO.game;

import pio.daw.catalog.game.*;
import pio.daw.catalog.game.GameUtil.GameOptions;


public class GameTestFabrizio {
	
	public GameOptions tipos(int numero) {
		return switch(numero) {
		case 0 -> GameOptions.scissors;
		default -> throw new IllegalArgumentException("Unexpected value: " + numero);
		
		};
		
	}
	
	public static void main(String[] args) {
		for(int i=0;i<10;i++) {
			
		}
	}
}
