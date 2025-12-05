
package project5;

import java.util.*;

/**
 * Maze node payload stored inside the BST, ordered alphabetically by name.
 * Left/right fields remain for compatibility with earlier code but are not used
 * by the generic BST implementation.
 */
// Author ChenyuWang251130
public class MazeNode implements Comparable<MazeNode> {
    // -health: The HP hero can gain from this Node.
    // -name: The variable for put this node into sorted location.
    public int health;
    public String name;

    //not used by BST<E>
    public MazeNode left;
    public MazeNode right;

    //not used by BST<E>
    //Initially, I wrote a usual BST class, only capable the MazeNode element(BST, not BST<E>),
    //this Constructor method is for that version. However After I submitted that
    //version to the autoGrader, I realized that I need to almost fully rewrite the
    //whole project since BST class is not capable to any data catigories except
    //MazeNode, but I want to keep the Constructor of my old version. You can ignore
    //this constructor and that two variable left and right.
    //@Overload
    // Build a node with explicit children references.
    /**
     * Builds a node with explicit child references.
     *
     * @param health health value granted by the node
     * @param name   node name
     * @param left   left child reference
     * @param right  right child reference
     */
    public MazeNode(int health, String name, MazeNode left, MazeNode right) {
        this.health = health;
        this.name = name;
        this.left = left;
        this.right = right;
    }
    //This is the new constructor for the BST<E> not BST.
    //@Overload
    /**
     * Builds a node with no child links for use in the generic BST.
     *
     * @param name   node name
     * @param health health value granted by the node
     */
    public MazeNode(String name, int health) {
        this(health, name, null, null);
    }

    /**
     * Compares nodes alphabetically by their name.
     *
     * @param other node to compare
     * @return comparison result based on the node name
     * @throws IllegalArgumentException if {@code other} is {@code null}
     */
    public int compareTo(MazeNode other) {
        if (other == null) throw new IllegalArgumentException("other is null");
        return this.name.compareTo(other.name);
    }

    /**
     * Represents this node using only its name.
     *
     * @return node name
     */
    public String toString() {
        return name;
    }
}
