package game;

import java.util.ArrayList;

import art.BlackJackHandleAdvanceArt;
import deck.BlackJackDeck;
import gameApp.ICardGameListener;
import hand.BlackJackHand;
import javafx.scene.control.Alert;
import player.BasePlayer;
import player.BlackJackAIPlayer;


public class AdvanceBlackJackGame {
	protected ArrayList<BasePlayer<BlackJackHand>> players = new ArrayList<BasePlayer<BlackJackHand>>();
	protected int numPlayers; 	
	protected int maxPlayers;
	int[] score = new int[8];
	private BlackJackDeck blackJackDesk;
	private BasePlayer<BlackJackHand> curPlayer;
	int curPlayerIndex = 0;
	ICardGameListener listener;
	public AdvanceBlackJackGame(int totalPlayers){
		maxPlayers = totalPlayers;
	}
	public void play() {
		listener.newGameStarted();
		curPlayer = players.get(0);
		blackJackDesk = new BlackJackDeck(); 
		blackJackDesk.shuffle();
		for(int i=0;i<players.size();i++)
			players.get(i).getHand().clearHand();
		for(int i=0;i<2;i++)
			for(int j=0;j<players.size();j++){
				players.get(j).getHand().addCard(blackJackDesk.dealCard());
			}
		curPlayerIndex =0;
		BlackJackHandleAdvanceArt.getInstance().dealerHand(players.get(players.size()-1).getHand());
		nextPlayer();
	}
	
	public void nextPlayer() {
		listener.nextPlayer();
		curPlayer = players.get(curPlayerIndex);
		BlackJackHandleAdvanceArt.getInstance().addToHBox(curPlayer.getHand());
		if(curPlayer instanceof BlackJackAIPlayer) {
			while(curPlayer.getHand().evaluateHand()<=17) {
			    	curPlayer.getHand().addCard(blackJackDesk.dealCard());
					BlackJackHandleAdvanceArt.getInstance().addToHBox(curPlayer.getHand());
			    }
			score[curPlayerIndex] = curPlayer.getHand().evaluateHand();
			BlackJackHandleAdvanceArt.getInstance().addToVBox(curPlayer.getHand());
			curPlayerIndex++;
			if(curPlayerIndex< maxPlayers) nextPlayer();
			else {
				listener.gameEnded();
				getResult();
			}
		}
		return;
	}
	public void getResult() {
		String winner = "Player: ";
		String loser = "Player: ";
		String draw = "Player: ";
		for(int i=0; i<maxPlayers - 1; i++){
			if((score[i]>score[maxPlayers-1] && score[i]<22) || (score[i]<22 && score[maxPlayers-1] > 22)) {
				winner = winner + (i+1) + " ";
			} else if(score[i]>21 ||(score[maxPlayers-1] < 22 && score[i]<score[maxPlayers-1])) {
				loser = loser + (i+1) + " ";
			}
			else if(score[i]==score[maxPlayers-1]) {
				draw = draw + (i+1) + " ";
			}
			BlackJackHand temp = new BlackJackHand();
			BlackJackHandleAdvanceArt.getInstance().addToHBox(temp);

		}
		String message = winner + " WIN, " + loser + "LOSE, " + draw + " DRAW";
		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setContentText(message);
		alert.setTitle("Result");
		alert.setHeaderText("Result");
		alert.show();
	};
	public void hit() {
		if(curPlayer instanceof BlackJackAIPlayer) return;
    	curPlayer.getHand().addCard(blackJackDesk.dealCard());
		BlackJackHandleAdvanceArt.getInstance().addToHBox(curPlayer.getHand());
		if(curPlayer.getHand().evaluateHand()>=21) stand();
	}
	public void stand() {
		score[curPlayerIndex] = curPlayer.getHand().evaluateHand();
		if(curPlayer instanceof BlackJackAIPlayer) return;
		BlackJackHandleAdvanceArt.getInstance().addToVBox(curPlayer.getHand());
		curPlayerIndex++;
		if(curPlayerIndex< maxPlayers) nextPlayer();
		return;
	}
	
	public void addPlayer(BasePlayer<BlackJackHand> newPlayer) {
		players.add(newPlayer);
	}
	
	public ArrayList<BasePlayer<BlackJackHand>> getPlayers() {
		return players;
	}
	public void setPlayers(ArrayList<BasePlayer<BlackJackHand>> players) {
		this.players = players;
	}
	public int getNumPlayers() {
		return numPlayers;
	}
	public void setNumPlayers(int numPlayers) {
		this.numPlayers = numPlayers;
	}
	public int getMaxPlayers() {
		return maxPlayers;
	}
	public void setMaxPlayers(int maxPlayers) {
		this.maxPlayers = maxPlayers;
	}
	public BasePlayer<BlackJackHand> getCurPlayer() {
		return curPlayer;
	}
	public void setCurPlayer(BasePlayer<BlackJackHand> curPlayer) {
		this.curPlayer = curPlayer;
	}
	public int getCurPlayerIndex() {
		return curPlayerIndex;
	}
	public void setCurPlayerIndex(int curPlayerIndex) {
		this.curPlayerIndex = curPlayerIndex;
	}
	public ICardGameListener getListener() {
		return listener;
	}
	public void setListener(ICardGameListener listener) {
		this.listener = listener;
	}
	
}
