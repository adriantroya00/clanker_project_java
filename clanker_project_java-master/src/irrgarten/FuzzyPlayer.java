package irrgarten;

import java.util.ArrayList;

/** @author Alvaro Perez Sanchez y Adrian Hernando Leal */
public class FuzzyPlayer extends Player {
    public FuzzyPlayer(Player other){
        super(other);
    }

    @Override 
    public Directions move(Directions direction, ArrayList<Directions> validMoves){
        int size = validMoves.size();
        boolean contained = validMoves.contains(direction);

        if (size > 0 && !contained) {
            return Dice.nextStep(validMoves.get(0), validMoves, getIntelligence());
        } else {
            return Dice.nextStep(direction, validMoves, getIntelligence());
        }
    }

    @Override 
    public float attack(){
        return sumWeapons() + Dice.intensity(getStrength());
    }

    @Override 
    protected float defensiveEnergy(){
        return sumShields() + Dice.intensity(getIntelligence());
    }
    
    @Override 
    public String toString(){
        return "Fuzzy " + super.toString();
    }
}
