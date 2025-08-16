package deck;

import java.util.Iterator;

import card.BlackJackCard;
import card.Card;

public class BlackJackDeck extends BaseDeck<BlackJackCard>{

	public BlackJackDeck(){		
//		super();
		String suit, value;
		BlackJackCard c;
		BlackJackCard.init();
		for(Iterator<String> i=Card.SUITS.keySet().iterator();i.hasNext();){
			suit = (String) i.next();
			for(Iterator<String> j=Card.VALUES.values().iterator();j.hasNext();){
				value = (String) j.next();
				c = new BlackJackCard(suit,value);
				cards.add(c);
			}
		}
	}
}
