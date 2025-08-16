package gameApp;

import art.HandleAdvanceArt;
import hand.BaseHand;
import player.ThirteenPlayer;

class AdvanceThirteenAppListener implements ICardGameListener{
	ThirteenApplication app;
	public AdvanceThirteenAppListener(ThirteenApplication t){
		app = t;
	} 
	public void handPlayed(BaseHand<?> h){	
		HandleAdvanceArt.getInstance().reAddCardImageHigh(h);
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
