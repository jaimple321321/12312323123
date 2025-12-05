
package project5;

import java.util.*;
// Author ChenyuWang251130
public class Maze extends BST<MazeNode> {

    private Hero man;
    private int mazeDepth;    // deepest leaf depth in EDGES
    private ArrayList<String> route;

    // Set up an empty maze with a new hero and empty route list.
    public Maze() {
        super();
        man = new Hero();
        route = new ArrayList<>();
    }

    // Keep original API used by BinaryTreeMaze
    // Add a node to the maze using the given name and health.
    public void add(String name, int health) {
        super.add(new MazeNode(name, health));
    }

    // Initialize hero health from the root node if it exists.
    public void setHp() {
        MazeNode r = super.getRoot();
        if (r != null) man.getHP(r.health);
    }

    // Return all paths that reach the deepest leaves.
    public ArrayList<String> getRoute() {
        return route;
    }

    // Find every valid path that reaches the deepest level.
    public void findPath() {
        if (root == null) return;

        // BST.height(): empty=0, leaf=1 (levels)
        // We need deepest leaf depth in edges (root depth=0): edges = levels - 1
        mazeDepth = super.height() - 1;

        route.clear();
        // life at root: collect root.health upon starting at root
        man = new Hero();
        man.getHP(root.data.health);
        findPathHelper("", root, 0, man);
    }

     //
     // life means current life after collecting curr.data.health already.
     // Travel rule (important for your failing cases):
     // moving to a child costs 1 life, this will eariler than gain health from node.
     // if you die during the move (life<0), you cannot "revive" by the health in the znew
     // after arriving, you gain hero's health
    private void findPathHelper(String path, Node<MazeNode> curr, int depth, Hero hero) {
        if (curr == null) return;
        if (hero.HP() < 0) return;

        String newPath = path.isEmpty() ? curr.data.name : path + " " + curr.data.name;

        // leaf
        if (curr.left == null && curr.right == null) {
            if (depth == mazeDepth) route.add(newPath);
            return;
        }

        if (curr.left != null) {
            //copy a hero reference
            Hero leftHero = new Hero(hero);
            if (leftHero.travel(curr.left.data)) {
                findPathHelper(newPath, curr.left, depth + 1, leftHero);
            }
        }

        if (curr.right != null) {
            Hero rightHero = new Hero(hero);
            if (rightHero.travel(curr.right.data)) {
                findPathHelper(newPath, curr.right, depth + 1, rightHero);
            }
        }
    }
}
