package player;

import java.util.*;

import game.AdvanceThirteenGame;
import game.BasicThirteenGame;
import hand.Hand;
import hand.VietnameseThirteenHand;

//for thirteen only
public class ThirteenAIPlayer extends ThirteenPlayer {
	public ThirteenAIPlayer(AdvanceThirteenGame g) {
		super(g);
	}
	public ThirteenAIPlayer(BasicThirteenGame g) {
		super(g);
	}
	public Hand getMove(IPlayerAction g) {
		hand.sort();
		ArrayList<VietnameseThirteenHand> v = g.legalMoves();//*note
		
		Hand h = (Hand) v.get((int)Math.floor(Math.random()*v.size()));//Random 1 cach danh hop le bat ky
		hand.removeCards(h);
		System.out.println("Random Player Move:"+h);
		return h;		
	}
	//public boolean
}
