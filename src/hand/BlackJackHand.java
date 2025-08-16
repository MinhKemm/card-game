package hand;

import java.util.ArrayList;
import java.util.Hashtable;
import card.BlackJackCard;

public class BlackJackHand extends BaseHand<BlackJackCard> {
	protected static Hashtable<String,String> handTypes = new Hashtable<String,String>();
	protected static boolean initialized = false;
	public BlackJackHand(){
		super();
		initialized = true;
	}
	public BlackJackHand(ArrayList<BlackJackCard> v){
		this();
		for(int i =0;i<v.size();i++){
			if(v.get(i).getClass().getName()=="Card")
				cards.add(v.get(i));
		}
	}
	public BlackJackHand(BlackJackCard c){
		this();
		cards.add(c);
	}
	

	public void addCards(BlackJackHand h){
		for(int i=0;i<h.cardCount();i++)
			addCard(h.getCard(i));
	}
	public boolean hasCard(BlackJackCard c){
		return cards.contains(c);
	}
	public int getCardValueInHand(int i){
		return getCard(i).getValueValue();
	}
	public BlackJackCard removeCard(int i){
		return (BlackJackCard) cards.remove(i);
	}
	public BlackJackCard removeCard(BlackJackCard c){
		cards.remove(c);
		return c;
	}	
	public void removeCards(BlackJackHand h){
		for(int i=0;i<h.cardCount();i++) {
			cards.remove(h.getCard(i));
		}
	}
	public String toString(){
		if(cards.size()==0) return "[skip]";
		String d = "[";
		for(int i = 0;i<cards.size();i++){
			d += getCard(i).toString();
			//if(i%5 == 0 && i!=0)
				//d += "\n";
		}
		return d+"]";
	}
	public int evaluateHand() {
		if(cardCount()<1) return 0;
		int temp = 0;
		int isT=0;
		for(int i=0;i<cardCount();i++) {
			temp += cards.get(i).evaluateCard();
			if(cards.get(i).getValue()=="A") isT++;
		}
		while(temp>21&&isT!=0) {
			temp -= 10;
			isT--;
		}
		return temp;
	}
	
	
}
