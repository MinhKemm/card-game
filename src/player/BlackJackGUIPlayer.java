package player;


import game.AdvanceBlackJackGame;
import game.BasicBlackJackGame;
import hand.BlackJackHand;

public class BlackJackGUIPlayer extends BasePlayer<BlackJackHand> {
	public BlackJackGUIPlayer(AdvanceBlackJackGame g) {
		super();
		hand = new BlackJackHand();

	}
	public BlackJackGUIPlayer(BasicBlackJackGame g) {
		super();
		hand = new BlackJackHand();

	}
}
