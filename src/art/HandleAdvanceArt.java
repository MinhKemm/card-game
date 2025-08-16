package art;
import java.util.ArrayList;
import card.BaseCard;
import card.Card;
import game.CardGame;
import game.AdvanceThirteenGame;
import hand.BaseHand;
import hand.Hand;
import hand.VietnameseThirteenHand;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import player.ThirteenGUIPlayer;
import player.ThirteenPlayer;

//import java.util.*;

public class HandleAdvanceArt{
    private static HandleAdvanceArt instance;
    private Hand selected;
	protected boolean selectable = false, openHand = false;
	private Hand curHand;
	private ThirteenPlayer curPlayer;
	private HBox playHandBox, currentHandBox;
	private AdvanceThirteenGame curGame;
	private static boolean isAdvance = false;
	HandleAdvanceArt(){ selected = (Hand) new VietnameseThirteenHand();}
    public static HandleAdvanceArt getInstance() {
        if (instance == null) {
            synchronized (HandleAdvanceArt.class) {
                if (instance == null) {
                    instance = new HandleAdvanceArt();
                }
            }
        }
        return instance; 
    }

    public void changePlayer(ThirteenPlayer newPlayer) {
    	curPlayer=newPlayer;
    	curHand=newPlayer.getHand();
    	selected.clearHand();
    	newPlayer.getHand().sort();
    	if(newPlayer instanceof ThirteenGUIPlayer) {
    		selectable = true;
        	reAddCardHigh(newPlayer.getHand());
        	if(curGame.allOthersPassed()) {
        		curGame.getControllingHand().clearHand();
        		curGame.setAllNotPassed();	
        	}
    	}
    	else {
    		selectable = false;
    		reAddCardImageDesk(newPlayer.getHand());
    	}
    }
    	
    public void reAddCardHigh(BaseHand<?> newHand) {
    	currentHandBox.getChildren().clear();
    	BaseCard temp;
    	for(int i =0; i<newHand.cardCount();i++) {
    		temp = newHand.getCard(i);
    		Image image = CardViewAdvance.getImage(temp.getSuit(),temp.getValue());
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(80); 
            imageView.setFitHeight(100); 
            imageView.setPreserveRatio(true);
            Button button = new Button();
            button.setGraphic(imageView);
            int indext = i;
            button.setOnAction(e ->{
            	if(HandleAdvanceArt.instance.selectCard(indext)) {
            		button.setOpacity(.3);
            	}
            	else button.setOpacity(1);
            	});
            currentHandBox.getChildren().add(button);
    	}
    }
    public void reAddCardImageHigh(BaseHand<?> newHand) {
    	playHandBox.getChildren().clear();
    	BaseCard temp;
    	
    	for(int i =0; i<newHand.cardCount();i++) {
    		temp = newHand.getCard(i);
    		Image image = CardViewAdvance.getImage(temp.getSuit(),temp.getValue()); 
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(80); 
            imageView.setFitHeight(100); 
            imageView.setPreserveRatio(true);
            playHandBox.getChildren().add(imageView);
    	}
    }
    public void reAddCardImageDesk(BaseHand<?> newHand) {
    	currentHandBox.getChildren().clear();
    	BaseCard temp;
    	for(int i =0; i<newHand.cardCount();i++) {
    		temp = newHand.getCard(i);
    		Image image = CardViewAdvance.getImage(temp.getSuit(),temp.getValue()); 

            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(80); // Set width for scaling
            imageView.setFitHeight(100); // Set height for scaling
            imageView.setPreserveRatio(true);
            currentHandBox.getChildren().add(imageView);
    	}
    }
    public void onSubmitClicked() {
    	if(selected.cardCount()<1||!selectable) return;
		ArrayList<VietnameseThirteenHand> v = ((AdvanceThirteenGame)curPlayer.getGame()).legalMoves();//*note
		boolean isLegal = false;
		for(int i=0;i<v.size();i++){
			isLegal = isLegal || ((Hand)v.get(i)).equals(selected);
		}
		if(isLegal){
			submitCardHigh();
		}
    }
    public void submitCardHigh() {
    	reAddCardImageHigh(selected);
    	curGame.setControllingHand(selected);
    	curPlayer.getHand().removeCards(selected);
    	curGame.setControllingPlayer(curPlayer);
		clearSelected();
    	curGame.nextTurn();
    	curGame.nextPlayer();
    }
    public void onSkipClicked() {
    	if(!selectable||curPlayer == curGame.getControllingPlayer()) {
    		Alert alert = new Alert(Alert.AlertType.INFORMATION);
    		alert.setContentText("This player cannot skip!");
    		alert.setTitle("Invalid move");
    		alert.setHeaderText("Cannot skip");
    		alert.show();
    		return;	
    	}
    	
    	curGame.setPassed();
    	curGame.nextTurn();
    	curGame.nextPlayer();
    }
    
    public boolean selectCard(int i) {
    	Card c = curHand.getCard(i);
    	if(selected.hasCard(c)) 
    	{ 
    		selected.removeCard(c);
    		return false;
    	}
    	selected.addCard(c);
    	return true;
    }
	public void addToSelected(Card c){
		selected.addCard(c);
	}
	public void addToSelected(Hand h){
		selected.addCards(h);
	}
	public void clearSelected(){
		selected.clearHand();
	}
	public boolean isSelectable() {
		return selectable;
	}
	public void setSelectable(boolean b) {
		selectable = b;
	}
	public boolean isOpenHand() {
		return openHand;
	}
	public void setOpenHand(boolean b) {
		openHand = b;
	}
	public Hand getCurHand(){
		return curHand;
	}
	public Hand getSelected(){
		return selected;
	}
	public void setSelected(Hand hand) {
		selected = hand;
	}

	public HBox getPlayHandBox() {
		return playHandBox;
	}

	public void setPlayHandBox(HBox playHandBox) {
		this.playHandBox = playHandBox;
	}

	public HBox getCurrentHandBox() {
		return currentHandBox;
	}

	public void setCurrentHandBox(HBox currentHandBox) {
		this.currentHandBox = currentHandBox;
	}
	public CardGame getCurGame() {
		return curGame;
	}
	public void setCurGame(AdvanceThirteenGame curGame) {
		this.curGame = curGame;
	}
	public static boolean isAdvance() {
		return isAdvance;
	}
	public static void setAdvance(boolean isAdvance) {
		HandleAdvanceArt.isAdvance = isAdvance;
	}
	
	
	
}