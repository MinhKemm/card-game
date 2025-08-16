package player;

import game.CardGame;
import hand.Hand;

public abstract class ThirteenPlayer extends BasePlayer<Hand>{

	public ThirteenPlayer(CardGame _game){
		game = _game;
	}
	public abstract Hand getMove(IPlayerAction g);
	public CardGame getGame(){
		return game;
	}

}
