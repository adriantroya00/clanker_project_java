package irrgarten;

public class WeaponCardDeck extends CardDeck<Weapon> {
    @Override 
    protected void addCards(){
        addCard(new Weapon(1.0f, 5));
        addCard(new Weapon(1.5f, 4));
        addCard(new Weapon(2.0f, 3));
        addCard(new Weapon(2.5f, 4));
        addCard(new Weapon(3.0f, 2));
    }
}