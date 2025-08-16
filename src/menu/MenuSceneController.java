package menu;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.stage.Stage;


public class MenuSceneController {
	
	
	@FXML
	private Button blackjack;
	
	
	@FXML
	private Button tienlen;
	
	public void tienlen() {
		Stage primaryStage = new Stage();
		try {
			Parent root = FXMLLoader.load(getClass().getResource("/gameApp/Game.fxml"));
			Scene scene = new Scene(root);
			primaryStage.setScene(scene);
			primaryStage.setTitle("Vietnamese Thirteen Game");
			Image icon = new Image(getClass().getResourceAsStream("/images/Aheart.png"));
	        primaryStage.getIcons().add(icon);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void blackjack() {
		Stage primaryStage = new Stage();
		try {
			Parent root = FXMLLoader.load(getClass().getResource("/gameApp/BlackJackGame.fxml"));
			Scene scene = new Scene(root);
			primaryStage.setScene(scene);
			primaryStage.setTitle("BlackJack Game");
			Image icon = new Image(getClass().getResourceAsStream("/images/Aheart.png"));
	        primaryStage.getIcons().add(icon);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
