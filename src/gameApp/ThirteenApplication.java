package gameApp;


import art.HandleAdvanceArt;
import art.HandleBasicArt;
import game.AdvanceThirteenGame;
import game.BasicThirteenGame;
import hand.VietnameseThirteenHand;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import player.ThirteenAIPlayer;
import player.ThirteenGUIPlayer;
import player.IPlayerAction;
import player.ThirteenPlayer;

import java.util.*;

public class ThirteenApplication extends Application implements IPlayerAction{
	AdvanceThirteenGame game;
	int numberOfPlayers = 4;

	public ThirteenApplication() {}
	
	public ThirteenApplication(AdvanceThirteenGame g) {//thêm 1 cái is advance đúng thì như này sai thì sinh cái basicistional
		g.setListener(new AdvanceThirteenAppListener(this));
		HandleAdvanceArt.getInstance().setCurGame(g);
		HandleAdvanceArt.setAdvance(true);
		HandleBasicArt.setBasic(false);
		g.play();
		
	}
	public ThirteenApplication(BasicThirteenGame g) {//thêm 1 cái is advance đúng thì như này sai thì sinh cái basicistional
		g.setListener(new BasicThirteenAppListener(this));
		HandleBasicArt.getInstance().setCurGame(g);
		g.play();
		HandleAdvanceArt.setAdvance(false);
		HandleBasicArt.setBasic(true);
	}
	
	public ArrayList<VietnameseThirteenHand> legalMoves(){
		return getGame().legalMoves();
	}
	public AdvanceThirteenGame getGame(){
		return game;
	}
	public static void advanced(int numHuman) {//if advance do hoa
	AdvanceThirteenGame foo = new AdvanceThirteenGame();
	
	ThirteenPlayer[] players = new ThirteenPlayer[4];
	
	for(int i=0; i<numHuman; i++) {
		players[i]=new ThirteenGUIPlayer(foo);
	}
	
	for(int i=numHuman; i<4; i++) {
		players[i]=new ThirteenAIPlayer(foo);
	}
	
//	players[0]=new ThirteenGUIPlayer(foo);
//	players[1]=new ThirteenAIPlayer(foo);
//	players[2]=new ThirteenGUIPlayer(foo);
//	players[3]=new ThirteenAIPlayer(foo);
	
	
	for(int i=0;i<players.length;i++)
		foo.addPlayer(players[i]);
	ThirteenApplication app = new ThirteenApplication(foo);
	 
}
	public static void basic(int numHuman) {//if advance do hoa
		BasicThirteenGame foo = new BasicThirteenGame();
		
		ThirteenPlayer[] players = new ThirteenPlayer[4];
		
		for(int i=0; i<numHuman; i++) {
			players[i]=new ThirteenGUIPlayer(foo);
		}
		
		for(int i=numHuman; i<4; i++) {
			players[i]=new ThirteenAIPlayer(foo);
		}
//		players[0]=new ThirteenGUIPlayer(foo);
//		players[1]=new ThirteenAIPlayer(foo);
//		players[2]=new ThirteenGUIPlayer(foo);
//		players[3]=new ThirteenAIPlayer(foo);
		
		
		for(int i=0;i<players.length;i++)
			foo.addPlayer(players[i]);
		ThirteenApplication app = new ThirteenApplication(foo);
		 
	}
	public int getNumberOfPlayers() {
		return numberOfPlayers;
	}
	
	public void setNumberOfPlayers(int i) {
		numberOfPlayers = i;
	}

	@Override
	public void start(Stage primaryStage) {
		try {
			Parent root = FXMLLoader.load(getClass().getResource("Game.fxml"));
			Scene scene = new Scene(root);
			primaryStage.setScene(scene);
			primaryStage.setTitle("Vietnamese Thirteen Game");
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
//	public static void Main(String[] args) throws IOException {
//		launch(args);
//	}
	

}