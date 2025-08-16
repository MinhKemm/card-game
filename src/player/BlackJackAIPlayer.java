package player;

import game.AdvanceBlackJackGame;
import game.BasicBlackJackGame;
import hand.BlackJackHand;

public class BlackJackAIPlayer extends BasePlayer<BlackJackHand> {
	public BlackJackAIPlayer(AdvanceBlackJackGame g) {
		super();
		hand = new BlackJackHand();
	}
	public BlackJackAIPlayer(BasicBlackJackGame g) {
		super();
		hand = new BlackJackHand();
	}
	public boolean isHit() {
		return (hand.evaluateHand()<=17);
	}
}
