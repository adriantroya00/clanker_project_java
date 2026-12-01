package irrgarten;

/**
 * @authors Alvaro Perez Sanchez y Adrian Hernando Leal 
 */
public class Weapon extends CombatElement{
    private float power;
    private int uses;

    //actualizada con herencia 
    public Weapon(float _power, int _uses){
        super(_power, _uses);
    }

    //Dejar, pero en CombatElement
    public float attack() {
        if (uses > 0) {
            uses--;
            return power;
        }
        return 0;
    }
 
    public String toString() {
       return "W" + super.toString();
    }

}
