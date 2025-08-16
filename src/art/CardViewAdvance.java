package art;

import javafx.scene.Parent;
import java.util.HashMap;
import card.BaseCard;
import javafx.scene.image.Image;

public class CardViewAdvance extends Parent {
	private static boolean inited = false;
	private static Image[][] cardImage = new Image[4][14];
    private static HashMap<String, Integer> cardValues = new HashMap<>();

    public CardViewAdvance() {}
	private static void init() {
		BaseCard.init(); 
	    cardValues.put("A", 1);
	    cardValues.put("2", 2);
	    cardValues.put("3", 3);
	    cardValues.put("4", 4);
	    cardValues.put("5", 5);
	    cardValues.put("6", 6);
	    cardValues.put("7", 7);
	    cardValues.put("8", 8);
	    cardValues.put("9", 9);
	    cardValues.put("10", 10);
	    cardValues.put("J", 11);
	    cardValues.put("Q", 12);
	    cardValues.put("K", 13);
		for(String suit : BaseCard.SUITS.keySet()) {
			for(String value : BaseCard.VALUES.keySet()) {
		        String imagePath = value + suit + ".png";
		        Image image = new Image(CardViewAdvance.class.getResourceAsStream("/images/" + imagePath),
		                50, 70, true, true);
		        cardImage[BaseCard.SUITS.get(suit)][cardValues.get(value)] = image;
			}
		}
		inited= true;
	}
	public static Image getImage(String suit, String value) {
		if(!inited) init();
		return cardImage[BaseCard.SUITS.get(suit)][cardValues.get(value)];
		}
}