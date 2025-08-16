package game;

import java.util.ArrayList;

import art.HandleBasicArt;
import deck.ThirteenDeck;
import gameApp.ICardGameListener;
import hand.Hand;
import hand.VietnameseThirteenHand;
import javafx.animation.PauseTransition;
import javafx.scene.control.Alert;
import javafx.util.Duration;
import player.IPlayerAction;
import player.ThirteenPlayer;
import player.ThirteenGUIPlayer;

public class BasicThirteenGame extends CardGame implements IPlayerAction{


	protected ThirteenDeck thirteenDeck;
	boolean[] passed;
	Hand controllingHand;
	ThirteenPlayer controllingPlayer;
	ICardGameListener listener;
	boolean gameInProgress = false;
	public BasicThirteenGame(){
		maxPlayers = 4;
		controllingHand = new VietnameseThirteenHand();
	}
	private int curPlayerIndext =0;
	public ArrayList<VietnameseThirteenHand> legalMoves(){
		ArrayList<VietnameseThirteenHand> hands = ((VietnameseThirteenHand)currentPlayer.getHand()).getPossibleHands();
		VietnameseThirteenHand h;
		for(int i=hands.size()-1;i>=0;i--){
			h = (VietnameseThirteenHand)hands.get(i);
			if(!canPlay(currentPlayer,h)){ 
				hands.remove(h); 
			}
		}
		return hands;
	}
	
	public void play(){
		listener.newGameStarted();
		controllingPlayer = getPlayer(0);
		controllingHand.clearHand();//đây là cái tay chung mà t bảo này, chọn lá nào thì add vào xong xóa hết lá cũ đi
		thirteenDeck = new ThirteenDeck(); 
		thirteenDeck.shuffle();
		for(int i=0;i<players.size();i++)
			getPlayer(i).getHand().clearHand();
		for(int i=0;i<13;i++)
			for(int j=0;j<players.size();j++){
				currentPlayer = getPlayer(j);
				currentPlayer.getHand().addCard(thirteenDeck.dealCard());
			}//nhét bài vào tay từng đứa sau cái này
		passed = new boolean[players.size()];
		for(int i=0;i<players.size();i++){
			passed[i]=false;
		}
		HandleBasicArt.getInstance().changePlayer(getPlayer(0));
		
		gameInProgress = true;
		curPlayerIndext =0;
		nextPlayer();
		}
	
	public void nextPlayer() {
		listener.nextPlayer();
		System.out.print(curPlayerIndext);
	    PauseTransition pause = new PauseTransition(Duration.seconds(1));
	    pause.setOnFinished(event -> {
			if(terminalTest(this)) return;
			currentPlayer = getPlayer(curPlayerIndext);
			HandleBasicArt.getInstance().changePlayer(currentPlayer);
			if(hasPassed(currentPlayer)){
				curPlayerIndext = (curPlayerIndext+1) % 4;
				nextPlayer();
				return;
				}
			if(allOthersPassed()){
				listener.newRound();
				controllingHand.clearHand();
				setAllNotPassed();	
			}
			if(currentPlayer instanceof ThirteenGUIPlayer) {
				return;
			}
		        Hand move = getPlayer(curPlayerIndext).getMove(this);
		        if (!move.isEmpty()) { // Player beats controlling hand
		            setControllingPlayer(currentPlayer);
		            playHand(currentPlayer, move);
		            listener.handPlayed(move);
		        	if(getPlayer(curPlayerIndext).getHand().isEmpty()) System.out.print("thang me m roi");
		        } else {
		            setPassed();
		            listener.playerPassed();
		        }
		        curPlayerIndext = (curPlayerIndext + 1) % 4;
		        nextPlayer(); 
		    });
		    pause.play(); 
	}
	
	public void nextTurn() {
        curPlayerIndext = (curPlayerIndext + 1) % 4;	
	}
	//pass
	public boolean hasPassed(ThirteenPlayer p){
		return passed[players.indexOf(p)];
	}
	public void setPassed(ThirteenPlayer p){
		passed[players.indexOf(p)] = true;
	}
	public void setPassed(){
		if(		passed[curPlayerIndext] == true) System.out.print("asdwwwarr");
		passed[curPlayerIndext] = true;
	}
	public void setNotPassed(ThirteenPlayer p){
		passed[players.indexOf(p)] = false;
	}
	public void setAllNotPassed(){
		for(int i=0;i<passed.length;i++) passed[i] = false;
	}
	public int numberPassed(){
		int sum = 0;
		for(int i=0;i<playersCount();i++){
			if(passed[i]) {
				sum++;
//				System.out.print(i);
//				System.out.print("   ");
			}
//			System.out.println();
		}
		return sum;
	}
	public boolean allOthersPassed(){
		
		return numberPassed()==players.size()-1; 
	}
	public void playHand(ThirteenPlayer p, Hand h){
		if(canPlay(p,h)) setControllingHand(h);	
	}
	public Hand getControllingHand(){
		return controllingHand;
	}
	public void setControllingHand(Hand h){
		controllingHand.clearHand();
		controllingHand.addCards(h);
	}
	public boolean canPlay(ThirteenPlayer p, Hand h) {
	    if (h.isEmpty() && p != getControllingPlayer()) {
	        return true;
	    }
	    if (p == getControllingPlayer() && getControllingHand().isEmpty() && !h.isEmpty()) {
	        return true;
	    }
	    if (h.getHandType(h) == h.getHandType(controllingHand) 
				&& h.evaluateHand() > getControllingHand().evaluateHand()) {
	        return true;
	    }
	    return false;
	}

	//tra ve dung neu 1 dua het bai(end game)
	public void getResult(int i) {
		Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setContentText("Player " + i + " WON");
		alert.setTitle("CONGRATULATION!!!");
		alert.setHeaderText("WINNER WINNER CHICKEN DINNER");
		alert.show();
	}
	
	public boolean terminalTest(BasicThirteenGame t){
		for(int i=0;i<players.size();i++){
			if(getPlayer(i).getHand().isEmpty()) { 
				getResult(i+1);
				return true;
			}
		}
		return false;
	}	
	//getter,setter,add
	public void addPlayer(ThirteenPlayer p){
		if(controllingPlayer == null) setControllingPlayer(p);
		players.add(p);
		p.setHand(new VietnameseThirteenHand());
	}
	public int playersCount(){
		return players.size();
	}
	public void setControllingPlayer(ThirteenPlayer p){
		controllingPlayer = p;
	}
	public ThirteenPlayer getControllingPlayer(){
		return controllingPlayer;
	}
	public int getPlayerIndex(ThirteenPlayer p){
		return players.indexOf(p);
	}
	public boolean isGameInProgress() {
		return gameInProgress;
	}
	public ICardGameListener getListener() {
		return listener;
	}
	public void setListener(ICardGameListener listener) {
		this.listener = listener;
	}

	public ThirteenPlayer getCurrentPlayer() {
		return currentPlayer;
	}
	public void setCurrentPlayer(ThirteenPlayer player) {
		currentPlayer = player;
	}
}


