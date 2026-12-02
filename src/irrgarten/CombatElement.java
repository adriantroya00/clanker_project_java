package irrgarten;

/**
 * @authors Alvaro Perez Sanchez y Adrian Hernando Leal
 */
public abstract class CombatElement {
    private float effect;
    private int uses;

    public CombatElement(float effect, int uses){
        this.effect = effect;
        this.uses = uses;
    }

    protected float produceEfect(){
        if(uses>0){
            uses--;
            return effect;
        }
        return 0.0f;
    }

    public boolean discard(){
        return Dice.discardElement(uses);
    }

    public String toString(){
        return "[" + effect + ", " + uses + "]"; 
    }
}