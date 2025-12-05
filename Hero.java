
package project5;
import java.util.*;

// Functions associated to Hero's status: the calculation
// of HP(movement) and the modification of HP.
// Author ChenyuWang251130
/**
 * Tracks the hero's health throughout maze traversal.
 */
public class Hero{
     // Record the current HP
     // It will decreases before moving.
    private int hp;

    // Default HP is zero, but we never use it.
    /**
     * Creates a hero with zero starting health.
     */
    public Hero(){
        hp = 0;
    }

    /**
     * Increases current health by the given loot value.
     *
     * @param loot health to gain
     */
    public void getHP(int loot){
        this.hp += loot;
    }

    /**
     * Reads current health value.
     *
     * @return current health
     */
    public int HP() { return hp; }


    /**
     * Creates a copy of another hero's health status.
     *
     * @param other hero to copy
     */
    public Hero(Hero other) { this.hp = other.hp; }


    /**
     * Spends one health to travel and gain the destination node's health if still alive.
     *
     * @param det destination maze node
     * @return {@code true} if the hero survives the move; otherwise {@code false}
     */
    public boolean travel(MazeNode det){
        hp -= 1;           // Pay
        if(hp < 0) return false;
        hp += det.health;  // Calculate
        return hp >= 0;
    }
}
