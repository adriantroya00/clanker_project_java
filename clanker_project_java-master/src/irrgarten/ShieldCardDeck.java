package irrgarten;

/** @author Alvaro Perez Sanchez y Adrian Hernando Leal */
public class ShieldCardDeck extends CardDeck<Shield> {
    @Override 
    protected void addCards(){
        addCard(new Shield(1.0f, 5));
        addCard(new Shield(1.5f, 4));
        addCard(new Shield(2.0f, 3));
        addCard(new Shield(2.5f, 4));
        addCard(new Shield(3.0f, 2));
    }
}
