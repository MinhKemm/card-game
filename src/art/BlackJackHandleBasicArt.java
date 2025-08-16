package art;

import card.BaseCard;
import game.BasicBlackJackGame;
import hand.BaseHand;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class BlackJackHandleBasicArt {

    private static BlackJackHandleBasicArt instance;
	private HBox playHandBox;
	private VBox showHandBox;
	private HBox dealerBox;
	private BasicBlackJackGame curGame;
	private static boolean isBasic = false;

	BlackJackHandleBasicArt(){}
    public static BlackJackHandleBasicArt getInstance() {
        if (instance == null) {
            synchronized (BlackJackHandleBasicArt.class) {
                if (instance == null) {
                    instance = new BlackJackHandleBasicArt();
                }
            }
        }
        return instance; 
    }
    
    public void addToVBox(BaseHand<?> H) {
    	BaseCard temp;
    	HBox c = new HBox();

    	for(int i =0; i<H.cardCount();i++) {
    		temp = H.getCard(i);
    		
    		Rectangle rectangle = new Rectangle(70,85);
            rectangle.setFill(Color.LIGHTBLUE); 
            rectangle.setStroke(Color.BLUE); 
            rectangle.setStrokeWidth(1); 
            Text text = new Text(temp.getSuit()+temp.getValue());
            text.setFont(Font.font("Arial", 12)); 
            text.setFill(Color.DARKBLUE); 
            StackPane stackPane = new StackPane();
            stackPane.getChildren().addAll(rectangle, text);
            
            c.getChildren().add(stackPane);
    	}
    	showHandBox.getChildren().add(c);

    }
    
        public void addToHBox(BaseHand<?> H) {
        	BaseCard temp;
        	playHandBox.getChildren().clear();
        	for(int i =0; i<H.cardCount();i++) {
        		temp = H.getCard(i);
        		
        		Rectangle rectangle = new Rectangle(70,85);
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
        public void dealerHand(BaseHand<?> H) {
        	BaseCard temp;
        	dealerBox.getChildren().clear();
        	for(int i =0; i<H.cardCount();i++) {
        		temp = H.getCard(i);
        		
        		Rectangle rectangle = new Rectangle(50,85);
                rectangle.setFill(Color.LIGHTBLUE); 
                rectangle.setStroke(Color.BLUE); 
                rectangle.setStrokeWidth(1); 
                Text text = new Text(temp.getSuit()+temp.getValue());
                text.setFont(Font.font("Arial", 12)); 
                text.setFill(Color.DARKBLUE); 
                StackPane stackPane = new StackPane();
                stackPane.getChildren().addAll(rectangle, text);
                
                dealerBox.getChildren().add(stackPane);
        	}
        }
        public void onHitDo() {
        	curGame.hit();
        }
        public void onStandDo() {
        	curGame.stand();
        }
		public BasicBlackJackGame getCurGame() {
			return curGame;
		}
		public void setCurGame(BasicBlackJackGame curGame) {
			this.curGame = curGame;
		}
		public HBox getPlayHandBox() {
			return playHandBox;
		}
		public void setPlayHandBox(HBox playHandBox) {
			this.playHandBox = playHandBox;
		}
		public VBox getShowHandBox() {
			return showHandBox;
		}
		public void setShowHandBox(VBox showHandBox) {
			this.showHandBox = showHandBox;
		}
		public static boolean isBasic() {
			return isBasic;
		}
		public static void setBasic(boolean isBasic) {
			BlackJackHandleBasicArt.isBasic = isBasic;
		}
		public HBox getDealerBox() {
			return dealerBox;
		}
		public void setDealerBox(HBox dealerBox) {
			this.dealerBox = dealerBox;
		}
        
}
