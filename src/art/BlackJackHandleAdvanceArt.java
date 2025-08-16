package art;

import card.BaseCard;
import game.AdvanceBlackJackGame;
import hand.BaseHand;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BlackJackHandleAdvanceArt {

    private static BlackJackHandleAdvanceArt instance;
	private HBox playHandBox;
	private VBox showHandBox;
	private HBox dealerBox;
	private AdvanceBlackJackGame curGame;
	private static boolean isAdvance = false;

	BlackJackHandleAdvanceArt(){}
    public static BlackJackHandleAdvanceArt getInstance() {
        if (instance == null) {
            synchronized (BlackJackHandleAdvanceArt.class) {
                if (instance == null) {
                    instance = new BlackJackHandleAdvanceArt();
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
    		Image image = CardViewAdvance.getImage(temp.getSuit(),temp.getValue()); 

            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(50); // Set width for scaling
            imageView.setFitHeight(70); // Set height for scaling
            imageView.setPreserveRatio(true);
            c.getChildren().add(imageView);
    	}
    	showHandBox.getChildren().add(c);
    }
    
        public void addToHBox(BaseHand<?> H) {
        	BaseCard temp;
        	playHandBox.getChildren().clear();
        	for(int i =0; i<H.cardCount();i++) {
        		temp = H.getCard(i);
        		Image image = CardViewAdvance.getImage(temp.getSuit(),temp.getValue()); 

                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(50); // Set width for scaling
                imageView.setFitHeight(70); // Set height for scaling
                imageView.setPreserveRatio(true);
                playHandBox.getChildren().add(imageView);
        	}
        }
        public void dealerHand(BaseHand<?> H) {
        	BaseCard temp;
        	dealerBox.getChildren().clear();
        	for(int i =0; i<H.cardCount();i++) {
        		temp = H.getCard(i);
        		Image image = CardViewAdvance.getImage(temp.getSuit(),temp.getValue()); 

                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(50); // Set width for scaling
                imageView.setFitHeight(70); // Set height for scaling
                imageView.setPreserveRatio(true);
                dealerBox.getChildren().add(imageView);
        	}
        }
        public void onHitDo() {
        	curGame.hit();
        }
        public void onStandDo() {
        	curGame.stand();
        }
		public AdvanceBlackJackGame getCurGame() {
			return curGame;
		}
		public void setCurGame(AdvanceBlackJackGame curGame) {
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
		public static boolean isAdvance() {
			return isAdvance;
		}
		public static void setAdvance(boolean isAdvance) {
			BlackJackHandleAdvanceArt.isAdvance = isAdvance;
		}
		public HBox getDealerBox() {
			return dealerBox;
		}
		public void setDealerBox(HBox dealerBox) {
			this.dealerBox = dealerBox;
		}
		
        
}
