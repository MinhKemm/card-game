package deck;
import java.util.*;
import card.Card;



public class ThirteenDeck extends BaseDeck<Card>{
	public ThirteenDeck(){		
//		super();
		String suit, value;
		Card c;
		Card.init();
		for(Iterator<String> i=Card.SUITS.keySet().iterator();i.hasNext();){
			suit = (String) i.next();
			for(Iterator<String> j=Card.VALUES.values().iterator();j.hasNext();){
				value = (String) j.next();
				c = new Card(suit,value);
				cards.add(c);
			}
		}
	}

	public static void main(String args[]){
		ThirteenDeck d = new ThirteenDeck();
		System.out.println(d);
		d.shuffle();
		System.out.println("Shuffled\n"+d);
		
		for(int i=0;i<10;i++){
			System.out.println("Deal card:"+d.dealCard()+" Card Count:"+d.cardCount());
		}
	}
}
