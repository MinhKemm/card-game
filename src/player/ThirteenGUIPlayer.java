//import java.util.*;
package player;

import game.AdvanceThirteenGame;
import game.BasicThirteenGame;
import hand.Hand;
import hand.VietnameseThirteenHand;
public class ThirteenGUIPlayer extends ThirteenPlayer {

	public ThirteenGUIPlayer(AdvanceThirteenGame g) {
		super(g);
	}
	public ThirteenGUIPlayer(BasicThirteenGame g) {
		super(g);
	}
	public Hand getMove(IPlayerAction g) {
		return (Hand) new VietnameseThirteenHand();
	}


}
