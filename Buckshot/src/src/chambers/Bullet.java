package src.chambers;

import src.players.Player;

public class Bullet extends Chamber {

	@Override
	public void shoot(Player player) {
		player.decreaseLife(1);
	}

}
