package gameApp;

import art.BlackJackHandleAdvanceArt;
import art.BlackJackHandleBasicArt;
import javafx.fxml.FXML;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

import javafx.scene.layout.VBox;

public class BlackJackGameController {
	 @FXML
	    private Button advancedButton;

	    @FXML
	    private Button standButton;

	    @FXML
	    private HBox playHBox;

	    @FXML
	    private Button hitButton;

	    @FXML
	    private Button basicButton;

	    @FXML
	    private ComboBox<Integer> numBot;

	    @FXML
	    private Label graphics;

	    @FXML
	    private VBox showHandVBox;

	    @FXML
	    private HBox dealerHand;

	    @FXML
	    private ComboBox<Integer> numHuman;



	
	public void initialize() {
		BlackJackHandleAdvanceArt.getInstance().setPlayHandBox(playHBox);
		BlackJackHandleAdvanceArt.getInstance().setShowHandBox(showHandVBox);
		BlackJackHandleAdvanceArt.getInstance().setDealerBox(dealerHand);
		BlackJackHandleBasicArt.getInstance().setPlayHandBox(playHBox);
		BlackJackHandleBasicArt.getInstance().setShowHandBox(showHandVBox);
		BlackJackHandleBasicArt.getInstance().setDealerBox(dealerHand);
		numHuman.getItems().addAll(1,2,3,4);
		numBot.getItems().addAll(1,2,3,4);
	}
	public void onBasicDo() {
		BlackJackApplication.basic((int)numHuman.getValue(), (int)numBot.getValue());
		hitButton.setVisible(true);
		standButton.setVisible(true);
		basicButton.setVisible(false);
		advancedButton.setVisible(false);
		graphics.setVisible(false);
		numHuman.setVisible(false);
		numBot.setVisible(false);
	} 
	public void onAdvancedDo() {
		BlackJackApplication.advanced((int)numHuman.getValue(), (int)numBot.getValue());
		hitButton.setVisible(true);
		standButton.setVisible(true);
		basicButton.setVisible(false);
		advancedButton.setVisible(false);
		graphics.setVisible(false);
		numHuman.setVisible(false);
		numBot.setVisible(false);
	} 
	public void onHitDo() {
		if(BlackJackHandleAdvanceArt.isAdvance()) {
			BlackJackHandleAdvanceArt.getInstance().onHitDo();
		}
		else if(BlackJackHandleBasicArt.isBasic()) {
			BlackJackHandleBasicArt.getInstance().onHitDo();
		}
	}
	public void onStando() {
		if(BlackJackHandleAdvanceArt.isAdvance()) {
			BlackJackHandleAdvanceArt.getInstance().onStandDo();
		}
		else if(BlackJackHandleBasicArt.isBasic()) {
			BlackJackHandleBasicArt.getInstance().onStandDo();
		}
	}
	
	
}
