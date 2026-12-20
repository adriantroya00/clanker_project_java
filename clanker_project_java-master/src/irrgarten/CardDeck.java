package irrgarten;

import java.util.ArrayList;
import java.util.Collections;

/** @author Alvaro Perez Sanchez y Adrian Hernando Leal */
public abstract class CardDeck<T extends CombatElement> {
    private ArrayList<T> cardDeck;

    public CardDeck() {
        this.cardDeck = new ArrayList<>();
    }

    
    protected abstract void addCards();

    protected void addCard(T card){
        cardDeck.add(card);
    }

    public T nextCard(){
        if(cardDeck.isEmpty()) {
            addCards();
            Collections.shuffle(cardDeck);
        }
        T card = cardDeck.get(0); 
        cardDeck.remove(0);
        return card;
    }

}
