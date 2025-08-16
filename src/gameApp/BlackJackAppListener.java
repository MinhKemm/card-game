package gameApp;
import hand.BaseHand;

public class BlackJackAppListener implements ICardGameListener{
	BlackJackApplication app;
	public BlackJackAppListener(BlackJackApplication t){
		app = t;
	} 

	public void handPlayed(BaseHand<?> h){	
		pause();
	}
	public void newGameStarted() {}
	public void nextPlayer() {}
	public synchronized void pause(){
		try{wait(1000);}
		catch(InterruptedException e){
		}
	}
	public void playerPassed(){	}
	public void newRound(){}
	public void gettingMove(){	}
	public void gameEnded() {	}
}
