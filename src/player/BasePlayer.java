package player;

import game.CardGame;
import hand.BaseHand;

public abstract class BasePlayer <T extends BaseHand<?>> {
	protected CardGame game;
	protected T hand;
	public BasePlayer() {	}
	public BasePlayer(CardGame game){
		this.game = game;
	}
	public T getHand(){
		return hand;
	}
	public void setHand(T hand){
		this.hand =  hand;
	}
	public CardGame getGame(){
		return game;
	}
}
