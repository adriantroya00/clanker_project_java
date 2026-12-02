package irrgarten;

/**
 * @authors Alvaro Perez Sanchez y Adrian Hernando Leal 
 */
public class Shield extends CombatElement{

    public Shield (float _protection, int _uses){
        super(_protection, _uses);
    }

    public float protect(){
        return produceEfect();
    }
    
    public String toString(){
        return "S" + super.toString();
    }
}
