package irrgarten;


/** @author Alvaro Perez Sanchez y Adrian Hernando Leal */
public class Monster extends LabyrinthCharacter {
    private static final int INITIAL_HEALTH = 5; // vida inicial    
    
    public Monster(String _name, float _intelligence , float _strength){
        super(_name, _intelligence, _strength, INITIAL_HEALTH); 
    }
    
    @Override 
    public float attack() {
        return Dice.intensity(getStrength()); // delega en dado: el ataque es un valor aletorio entre [0, strength)
    }
    
    @Override 
    public boolean defend(float receivedAttack){
        boolean isDead = this.dead();                               // comprobamos si el monstruo esta muerto
        
        if (!isDead) {                                              // si sigue vivo
            float defensiveEnergy = Dice.intensity(getIntelligence());   // se calcula su energía defensiva entre [0, inteligencia)
            
            if (defensiveEnergy < receivedAttack) { // si esa defensa no alcanza al ataque recibido
                gotWounded(); // recibe una herida
                isDead = dead();
            }
        }
        return isDead;
    }
    
    @Override 
    public String toString() {
        return "Monstruo {" + super.toString() + "\n}";
    }
}

