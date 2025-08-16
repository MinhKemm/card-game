package gameApp;

import art.HandleBasicArt;
import hand.BaseHand;
import player.ThirteenPlayer;

public class BasicThirteenAppListener implements ICardGameListener {
	ThirteenApplication app;
	public BasicThirteenAppListener(ThirteenApplication t){
		app = t;
	} 
	public void handPlayed(BaseHand<?> h){	
		HandleBasicArt.getInstance().reAddCardImageHigh(h);
		}

	public void newGameStarted() {}
	public void nextPlayer() {}
	public void playerWon(ThirteenPlayer p) {}
	public synchronized void pause(){
		try{wait(1000);}
		catch(InterruptedException e){
		}
	}
	public void playerPassed(){}
	public void newRound(){}
	public void gettingMove(){}
	public void gameEnded() {}
}
