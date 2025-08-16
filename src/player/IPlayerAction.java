package player;

import java.util.*;

import hand.VietnameseThirteenHand;
public interface IPlayerAction {
	ArrayList<VietnameseThirteenHand> legalMoves();
}
