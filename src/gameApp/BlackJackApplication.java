package gameApp;

import art.BlackJackHandleAdvanceArt;
import art.BlackJackHandleBasicArt;
import game.AdvanceBlackJackGame;
import game.BasicBlackJackGame;
import hand.BlackJackHand;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import player.BasePlayer;
import player.BlackJackGUIPlayer;
import player.BlackJackAIPlayer;


public class BlackJackApplication extends Application {
	AdvanceBlackJackGame game;
	int numbHuman;
	private static int maxPlayer;
	public BlackJackApplication() {}
	public BlackJackApplication(AdvanceBlackJackGame g) {//thêm 1 cái is advance đúng thì như này sai thì sinh cái basicistional
		g.setListener(new BlackJackAppListener(this));
		BlackJackHandleAdvanceArt.setAdvance(true);
		BlackJackHandleBasicArt.setBasic(false);
		BlackJackHandleAdvanceArt.getInstance().setCurGame(g);
		g.play();
	}
	public BlackJackApplication(BasicBlackJackGame g) {//thêm 1 cái is advance đúng thì như này sai thì sinh cái basicistional
		g.setListener(new BlackJackAppListener(this));
		BlackJackHandleAdvanceArt.setAdvance(false);
		BlackJackHandleBasicArt.setBasic(true);
		BlackJackHandleBasicArt.getInstance().setCurGame(g);

		g.play();
		
	}
	
	public static void basic(int numHuman, int numBot) {
		BasicBlackJackGame foo = new BasicBlackJackGame(numHuman+numBot);
		
		BasePlayer<BlackJackHand>[] players = new BasePlayer[numHuman + numBot];
		
		for(int i=0; i < numHuman; i++) {
			players[i]=new BlackJackGUIPlayer(foo);
		}
		
		for( int i= numHuman; i< numHuman + numBot; i++) {
			players[i]=new BlackJackAIPlayer(foo);
		}
		
		
//		players[0]=new BlackJackGUIPlayer(foo);//GUI-> nguoi
//		players[1]=new BlackJackGUIPlayer(foo);//AI--> may
//		players[2]=new BlackJackGUIPlayer(foo);
//		players[3]=new BlackJackAIPlayer(foo);
		
		for(int i=0;i<players.length;i++)
			foo.getPlayers().add(players[i]);
		
		BlackJackApplication app = new BlackJackApplication(foo);
	}
	
	public static void advanced(int numHuman, int numBot) {
		AdvanceBlackJackGame foo = new AdvanceBlackJackGame(numHuman+numBot);
		
		BasePlayer<BlackJackHand>[] players = new BasePlayer[numHuman + numBot];
		
		for(int i=0; i < numHuman; i++) {
			players[i]=new BlackJackGUIPlayer(foo);
		}
		
		for( int i= numHuman; i< numHuman + numBot; i++) {
			players[i]=new BlackJackAIPlayer(foo);
		}
		
		for(int i=0;i<players.length;i++)
			foo.getPlayers().add(players[i]);
		
		BlackJackApplication app = new BlackJackApplication(foo);
	}
	@Override
	public void start(Stage primaryStage) {
        
		try {
			Parent root = FXMLLoader.load(getClass().getResource("BlackJackGame.fxml"));
			Scene scene = new Scene(root);
			primaryStage.setScene(scene);
			primaryStage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
//	public static void main(String[] args) throws IOException {
//		launch(args);
//	}
	
	
}
