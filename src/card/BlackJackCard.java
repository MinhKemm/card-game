package card;

import java.util.Hashtable; 

public class BlackJackCard extends BaseCard 
{
	public BlackJackCard(String suit, String value){
		super(suit,value);
	}
	public static Hashtable<String,Integer> VALUEVALUES = new Hashtable<String,Integer>();
	public static void init(){
		BaseCard.init();
		VALUEVALUES.put(Card.ACE,Integer.valueOf(11));
		VALUEVALUES.put(Card.TWO,Integer.valueOf(2));
		VALUEVALUES.put(Card.THREE,Integer.valueOf(3));
		VALUEVALUES.put(Card.FOUR,Integer.valueOf(4));
		VALUEVALUES.put(Card.FIVE,Integer.valueOf(5));
		VALUEVALUES.put(Card.SIX,Integer.valueOf(6));
		VALUEVALUES.put(Card.SEVEN,Integer.valueOf(7));
		VALUEVALUES.put(Card.EIGHT,Integer.valueOf(8));
		VALUEVALUES.put(Card.NINE,Integer.valueOf(9));
		VALUEVALUES.put(Card.TEN,Integer.valueOf(10));
		VALUEVALUES.put(Card.JACK,Integer.valueOf(10));
		VALUEVALUES.put(Card.QUEEN,Integer.valueOf(10));
		VALUEVALUES.put(Card.KING,Integer.valueOf(10));
	}
	public int getValueValue(){
		return VALUEVALUES.get(value);
	}
	public int evaluateCard() {
		return VALUEVALUES.get(value);
	}
}
