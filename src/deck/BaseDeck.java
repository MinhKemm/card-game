package deck;

import java.util.ArrayList;
import java.util.Random;

import card.BaseCard;
import card.Card;

public class BaseDeck<T extends BaseCard> { 
//	private static BaseDeck<?> instance;
	ArrayList<T> cards = new ArrayList<T>();
//	public BaseDeck(){
//		if(instance != null){
//			cards.clear();
//			for(int i=0;i<instance.cardCount();i++){
//				cards.add(instance.getCard(i));
//			}
//		}
//	}
//	public BaseDeck<?> getInstance() {
//        if (instance == null) {
//            synchronized (ThirteenDeck.class) { // Đảm bảo thread-safety
//                if (instance == null) {
//                    instance = new BaseDeck();
//                }
//            }
//        }
//        return instance;
//	}

	public void shuffle(){
	    Random rand = new Random();
	    T temp;
	    for (int i = cards.size() - 1; i > 0; i--) {
	        int j = rand.nextInt(i + 1);
	        // Hoán đổi cards[i] với cards[j]
	        temp = cards.get(i);
	        cards.set(i, cards.get(j));
	        cards.set(j, temp);
	    }
	}

	public Card getCard(int i){
		return (Card) cards.get(i);	
	}
	public T dealCard(){//*note
		T c;
		if(cards.size() == 0) return null;
		c = (T)cards.get(cards.size()-1);
		cards.remove(c);
//		c = (Card) cards.remove(0);
		
		
				
		return c;
	}
	public int cardCount(){
		return cards.size();
	}
}
