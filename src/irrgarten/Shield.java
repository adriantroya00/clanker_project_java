package irrgarten;

/**
 * @authors Alvaro Perez Sanchez y Adrian Hernando Leal 
 */
public class Shield extends CombatElement{
    private float protection;
    private int uses;

    public Shield (float _protection, int _uses){
        super(_protection, _uses);
    }

    public float protect(){
        if(uses>0){
            uses--;
            return protection;
        }
        return 0;
    }
    
    public String toString(){
        return "S" + super.toString();
    }
}
