package irrgarten;

import java.util.ArrayList;
import java.util.Iterator;

/** @author Alvaro Perez Sanchez y Adrian Hernando Leal */
public class Player extends LabyrinthCharacter{

    private static final int MAX_WEAPONS = 2;           // maximo numero de armas
    private static final int MAX_SHIELDS = 3;           // maximo numero de escudos
    private static final int INITIAL_HEALTH = 10;       // maximos puntos de salud
    private static final int HITS2LOSE = 3;             // golpes consecutivos para retirarse de un combate
    private char number;                                // numero jugador
    private int consecutiveHits = 0;                    // golpes recibidos seguidos sin pararlos
    private ArrayList<Weapon> weapons;                  // arrays de armas y escudos
    private ArrayList<Shield> shields;
    private WeaponCardDeck weaponCardDeck;
    private ShieldCardDeck shieldCardDeck;
    
    //el nombre se debe inicializar como Player#numero
    public Player( char _number, float _intelligence, float _strength){
        super("Jugador #" + _number, _intelligence, _strength, INITIAL_HEALTH);

        this.number = _number;
        this.consecutiveHits = 0;
        this.weapons = new ArrayList<>();
        this.shields = new ArrayList<>();
        this.weaponCardDeck = new WeaponCardDeck();
        this.shieldCardDeck = new ShieldCardDeck();
    }

    public Player(Player other){
        super(other);
        this.number = other.number;
        this.consecutiveHits = other.consecutiveHits;
        this.weapons = new ArrayList<>(other.weapons);
        this.shields = new ArrayList<>(other.shields);
        this.weaponCardDeck = other.weaponCardDeck;
        this.shieldCardDeck = other.shieldCardDeck;
    }
    
    public void resurrect() {
        // vacia armas y escudos
        this.weapons.clear();
        this.shields.clear();
        // restaura salud inicial
        setHealth(INITIAL_HEALTH);
        resetHits();
    }

     public char getNumber() {
        return this.number; 
    }
                                            
    public Directions move(Directions direction, ArrayList<Directions> validMoves){     // recibe una direccion y una lista con los movimientos validos
        int size = validMoves.size();                                                   // comprobamos cuantos movimientos validos hay
        boolean contained = validMoves.contains(direction);                             // comprobamos si la direccion pedida es valida

        if (size > 0 && !contained) {                                                   // si hay posiciones validas pero no esta incluida la pasada
            return validMoves.get(0);                                                   // devolvemos la primera direccion valida 
        } else {                                                                        // si la direccion es valida o no hay movimientos posibles
            return direction;                                                           // devolvemos la direccion pedida, si no es valida se encargara puPlayer2D de no mover al jugador
        }
    }

    public float attack() {
        return getStrength() + this.sumWeapons(); // fuerza base mas lo que aporta cada arma
    }

    public boolean defend( float receivedAttack ) {
        return this.manageHit(receivedAttack); // accion defensa. Delega en manageHit
    }

    public void receiveReward(){
        // se pide al dado cuantas armas o escudos le tocan
        int wReward = Dice.weaponsReward();
        int sReward = Dice.shieldsReward();

        // para cada uno, se crea el objeto y lo recibe
        for (int i = 1; i <= wReward; i++) { 
            Weapon wnew = this.newWeapon();
            this.receiveWeapon(wnew);
        }

        for (int i = 1; i <= sReward; i++) {
            Shield snew = this.newShield();
            this.receiveShield(snew);
        }

        // se suma una cantidad aleatoria de salud
        setHealth(getHealth() + Dice.healthReward());
    }

    @Override 
    public String toString() {
        // creamos el string de armas
        String armas = "";
        for (Weapon w : weapons) {
            armas += w + " ";
        }

        // creamos el string de escudos
        String escudos = "";
        for (Shield sh : shields) {
            escudos += sh + " ";
        }

        return  "Jugador {" + super.toString() + 
                "\nNumero = " + this.number +
                "\nHits Consecutivos = " + this.consecutiveHits +
                "\nArmas = " + armas + //probar con weapons
                "\nEscudos = " + escudos + //probar con shields
                "\n}\n";
    }

    private void receiveWeapon(Weapon w){
        Iterator<Weapon> it = weapons.iterator(); // creamos un iterador para gestionar las armas
        while (it.hasNext()) {                    // mientras q haya armas
            Weapon wi = it.next();                // recorremos el siguiente arma
            if (wi.discard()) {                   // comprobamos si tiene q eliminarse el arma
                it.remove();                      // borra el elemento actual de forma segura
            }   
        }

        if (weapons.size() < MAX_WEAPONS) { // si hay hueco
            weapons.add(w);                 // se añade un arma
        }
    }

    private void receiveShield(Shield s){ 
        Iterator<Shield> it = shields.iterator(); // se limpia el inventario de escudos
        while (it.hasNext()) {
            Shield si = it.next();
            if (si.discard()) {
                it.remove();
            }
        }

        if (shields.size() < MAX_SHIELDS) { // si hay hueco
            shields.add(s); // se añade un escudo
        }
    }

    private Weapon newWeapon() {
        return weaponCardDeck.nextCard();
    }

    private Shield newShield() {
        return shieldCardDeck.nextCard();
    }
 
    protected  float sumWeapons() {
        float sumTotal = 0.0f;
        for (Weapon weapon : this.weapons) {    // recorren lista
            if (weapon != null) {               // si hay arma
                sumTotal += weapon.attack();    // acumulan ataque
            }
        }
        return sumTotal;
    }
    
    protected  float sumShields() {
        float sumTotal = 0.0f;
        for (Shield shield : this.shields) { // recorren lista
            if (shield != null) {
                sumTotal += shield.protect(); // acumulan defensa
            }
        }
        return sumTotal;
    }
    
    protected  float defensiveEnergy() {
        return getIntelligence() + this.sumShields(); // equivalente defensivo de attack
    }
    
    private boolean manageHit(float receivedAttack){
        float defense = this.defensiveEnergy();
        
        if (defense < receivedAttack) { // si la defensa no alcanza el ataque
            this.gotWounded();          // -1 de salud
            this.incConsecutiveHits();  // suma 1 a la racha de golpes seguidos
        } else {                        // si defiende el ataque
            this.resetHits();           // se reinicia la racha
        }
        
        boolean lose;
        
        if ((consecutiveHits == HITS2LOSE) || (dead())) {   // si los golpes seguidos llegan a 3 o muere
            this.resetHits();                               // resetea la racha
            lose = true;                                    // pierde
        } else {
            lose = false;
        }
        
        return lose;
    }
    
    private void resetHits() {
        this.consecutiveHits = 0;
    }
        
    private void incConsecutiveHits() {
        this.consecutiveHits++; 
    }        
}
    
    
    