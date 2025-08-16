package gameApp;

import art.HandleAdvanceArt;
import art.HandleBasicArt;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class GameController {
	@FXML
    private Button advancedButton;

    @FXML
    private HBox playHandBox;

    @FXML
    private HBox currentHandBox;

    @FXML
    private Button submit;

    @FXML
    private Button basicButton;

    @FXML
    private Button skip;
    
    @FXML
    private Label graphics;
    
    @FXML
    private ComboBox<Integer> numHuman;


	
	
	public void initialize() {
		HandleAdvanceArt.getInstance().setCurrentHandBox(currentHandBox);
		HandleAdvanceArt.getInstance().setPlayHandBox(playHandBox);
		HandleBasicArt.getInstance().setCurrentHandBox(currentHandBox);
		HandleBasicArt.getInstance().setPlayHandBox(playHandBox);
		numHuman.getItems().addAll(1,2,3,4);
	}
	public void onAdvancedDo() {
		ThirteenApplication.advanced((int)numHuman.getValue());
		submit.setVisible(true);
		skip.setVisible(true);
		advancedButton.setVisible(false);
		basicButton.setVisible(false);
		graphics.setVisible(false);
		numHuman.setVisible(false);
	} 
	
	public void onBasicDo() {
		ThirteenApplication.basic(numHuman.getValue());
		submit.setVisible(true);
		skip.setVisible(true);
		advancedButton.setVisible(false);
		basicButton.setVisible(false);
		graphics.setVisible(false);
		numHuman.setVisible(false);
	}
	public void submitDo() {
		//			ThirteenApplication.oldMain();
		if(HandleAdvanceArt.isAdvance()) {
			HandleAdvanceArt.getInstance().onSubmitClicked();
		}
		if(HandleBasicArt.isBasic()) {
			HandleBasicArt.getInstance().onSubmitClicked();
		}
	}
	public void onSkipDo() {
		if(HandleAdvanceArt.isAdvance()) {
			HandleAdvanceArt.getInstance().onSkipClicked();
		}
		if(HandleBasicArt.isBasic()) {
			HandleBasicArt.getInstance().onSkipClicked();
		}
	}
}
