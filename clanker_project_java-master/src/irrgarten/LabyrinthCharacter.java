package irrgarten;

/** @author Alvaro Perez Sanchez y Adrian Hernando Leal */
public abstract class LabyrinthCharacter {
    private static final int NO_POS = -1;
    private String name;
    private float intelligence;
    private float strength;
    private float health;
    private int row;
    private int col;

    public LabyrinthCharacter(String _name, float _intelligence, float _strenght, float _health){
        this.name = _name;
        this.intelligence = _intelligence;
        this.strength = _strenght;
        this.health = _health;
        this.row = NO_POS;
        this.col = NO_POS;
    }

    public LabyrinthCharacter(LabyrinthCharacter other){
        this.name = other.name;
        this.intelligence = other.intelligence;
        this.strength = other.strength;
        this.health = other.health;
        this.row = other.row;
        this.col = other.col;
    }

    public boolean dead(){
        return(this.health <= 0.0f);
    }

    public int getRow(){
        return this.row;
    }

    public int getCol(){
        return this.col;
    }

    protected float getIntelligence(){
        return this.intelligence;
    }

    protected float getStrength(){
        return this.strength;
    }

    protected float getHealth(){
        return this.health;
    }

    protected void setHealth(float _health){
        this.health = _health;
    }

    public void setPos( int _row, int _col){
        this.row = _row;
        this.col = _col;
    }
    
    @Override 
    public String toString(){
        return  "\nNombre = " + this.name +
                "\nInteligencia = " + this.intelligence + 
                "\nFuerza = " + this.strength + 
                "\nVida = " + this.health + 
                "\nFila = " + this.row + 
                "\nColumna = " + this.col;
    }

    protected void gotWounded(){
        this.health--;
    }

    // Los hijos van a tener q implementar cada uno su funcion
    public abstract float attack();

    public abstract boolean defend(float attack);

}
