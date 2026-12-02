package irrgarten;

/**
 * @authors Alvaro Perez Sanchez y Adrian Hernando Leal 
 */
public class Weapon extends CombatElement{
    //actualizada con herencia 
    public Weapon(float _power, int _uses){
        super(_power, _uses);
    }

    //Dejar, pero en CombatElement
    public float attack() {
        return produceEfect();
    }
 
    public String toString() {
       return "W" + super.toString();
    }

}
