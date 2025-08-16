package art;
import java.util.ArrayList;
import card.BaseCard;
import card.Card;
import game.CardGame;
import game.BasicThirteenGame;
import hand.BaseHand;
import hand.Hand;
import hand.VietnameseThirteenHand;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;

import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import player.ThirteenGUIPlayer;
import player.ThirteenPlayer;
public class HandleBasicArt {
	    private static HandleBasicArt instance;
	    private Hand selected;
		protected boolean selectable = false, openHand = false;
		private Hand curHand;
		private ThirteenPlayer curPlayer;
		private HBox playHandBox, currentHandBox;
		private BasicThirteenGame curGame;
		private static boolean isBasic = false;

		public HandleBasicArt(){ selected = (Hand) new VietnameseThirteenHand();}
	    public static HandleBasicArt getInstance() {
	        if (instance == null) {
	            synchronized (HandleBasicArt.class) {
	                if (instance == null) {
	                    instance = new HandleBasicArt();
	                }
	            }
	        }
	        return instance; 
	    }

	    public void changePlayer(ThirteenPlayer newPlayer) {
	    	System.out.print(curGame.getControllingHand());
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
	    		Rectangle rectangle = new Rectangle(70,90); 
	            rectangle.setFill(Color.LIGHTBLUE); 
	            rectangle.setStroke(Color.BLUE); 
	            rectangle.setStrokeWidth(1); 
	            Text text = new Text(temp.getSuit()+temp.getValue());
	            text.setFont(Font.font("Arial", 12)); 
	            text.setFill(Color.DARKBLUE); 
	            StackPane stackPane = new StackPane();
	            stackPane.getChildren().addAll(rectangle, text);
	            Button button = new Button();
	            button.setGraphic(stackPane);
	            int indext = i;
	            button.setOnAction(e ->{
	            	if(HandleBasicArt.instance.selectCard(indext)) {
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
	    		Rectangle rectangle = new Rectangle(70,90);
	            rectangle.setFill(Color.LIGHTBLUE); 
	            rectangle.setStroke(Color.BLUE); 
	            rectangle.setStrokeWidth(1); 
	            Text text = new Text(temp.getSuit()+temp.getValue());
	            text.setFont(Font.font("Arial", 12)); 
	            text.setFill(Color.DARKBLUE); 
	            StackPane stackPane = new StackPane();
	            stackPane.getChildren().addAll(rectangle, text);
	            
	            playHandBox.getChildren().add(stackPane);
	    	}
	    }
	    public void reAddCardImageDesk(BaseHand<?> newHand) {
	    	currentHandBox.getChildren().clear();
	    	BaseCard temp;
	    	for(int i =0; i<newHand.cardCount();i++) {
	    		temp = newHand.getCard(i);
	    		Rectangle rectangle = new Rectangle(70,90);
	            rectangle.setFill(Color.LIGHTBLUE); 
	            rectangle.setStroke(Color.BLUE); 
	            rectangle.setStrokeWidth(1); 
	            Text text = new Text(temp.getSuit()+temp.getValue());
	            text.setFont(Font.font("Arial", 12)); 
	            text.setFill(Color.DARKBLUE);
	            StackPane stackPane = new StackPane();
	            stackPane.getChildren().addAll(rectangle, text);
	          
	            currentHandBox.getChildren().add(stackPane);
	    	}
	    }
	    public void onSubmitClicked() {
	    	if(selected.cardCount()<1||!selectable) return;
			ArrayList<VietnameseThirteenHand> v = ((BasicThirteenGame)curPlayer.getGame()).legalMoves();//*note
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
	    	if(curPlayer.getHand().isEmpty()) System.out.print("thang me m roi");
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
	    	curGame.setPassed();//*note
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
		public void setCurGame(BasicThirteenGame curGame) {
			this.curGame = curGame;
		}
		public static boolean isBasic() {
			return isBasic;
		}
		public static void setBasic(boolean isBasic) {
			HandleBasicArt.isBasic = isBasic;
		}
		
}
