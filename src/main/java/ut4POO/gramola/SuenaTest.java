package ut4POO.gramola;

import javax.sound.sampled.LineUnavailableException;

public class SuenaTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		try {
			Suena.suena(587, 100);
			Thread.sleep(500);
			Suena.suena(659, 100);
			Thread.sleep(500);
			Suena.suena(262, 100);
			Thread.sleep(500);
			Suena.suena(392, 100);
			Thread.sleep(500);
			
		} catch (LineUnavailableException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
