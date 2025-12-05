package project5;
import java.util.*;


/**
 * Generic Binary Search Tree (BST) storing elements in default sorted order.
 * <p>
 * Includes basic tree operations, multiple iterator strategies, height helpers,
 * and pretty-print functionality. Height uses the convention empty tree = 0 and
 * leaf = 1.
 * </p>
 *
 * @param <E> element type
 */
public class BST<E extends Comparable<? super E>> implements Iterable<E> {

    // Tree node .
    /**
     * Tree node container for element data and child references.
     */
    protected static class Node<E> {
        E data;
        Node<E> left, right;

        /**
         * Store element value in a new node.
         *
         * @param data element to store in the node
         */
        Node(E data) { this.data = data; }
    }

    protected Node<E> root;
    protected int size;

    /**
     * Constructs an empty BST.
     */
    public BST() {
        root = null;
        size = 0;
    }

    /**
     * Constructs a BST by inserting all items from a collection in iteration order.
     *
     * @param data collection of elements to insert
     * @throws IllegalArgumentException if {@code data} is {@code null}
     */
    public BST(Collection<? extends E> data) {
        this();
        if (data == null) throw new IllegalArgumentException("data is null");
        for (E e : data) add(e);
    }

    /**
     * Constructs a BST by inserting all items from an array.
     *
     * @param data array of elements to insert
     * @throws IllegalArgumentException if {@code data} is {@code null}
     */
    public BST(E[] data) {
        this();
        if (data == null) throw new IllegalArgumentException("data is null");
        for (E e : data) add(e);
    }

    /**
     * Returns the number of elements in the tree.
     *
     * @return element count
     */
    public int size() { return size; }
    /**
     * Checks whether the tree has no elements.
     *
     * @return {@code true} if the tree is empty; otherwise {@code false}
     */
    public boolean isEmpty() { return size == 0; }

    /**
     * Removes all nodes from the tree.
     */
    public void clear() {
        root = null;
        size = 0;
    }

    /**
     * Computes the height of the entire tree where an empty tree has height 0 and a leaf has height 1.
     *
     * @return height of the tree
     */
    public int height() { return height(root); }

    /**
     * Alias for the {@link #height()} method to preserve older API usage.
     *
     * @return height of the tree
     */
    public int depth() { return height(); }

    /**
     * Computes the height for a given subtree.
     *
     * @param n subtree root
     * @return height of the subtree
     */
    protected int height(Node<E> n) {
        if (n == null) return 0;
        return 1 + Math.max(height(n.left), height(n.right));
    }

    /**
     * Retrieves the data stored at the root node.
     *
     * @return root element data, or {@code null} if the tree is empty
     */
    public E getRoot() {
        return root == null ? null : root.data;
    }

    /**
     * Adds an item to the tree if absent.
     *
     * @param item element to insert
     * @return {@code true} if the element was inserted; {@code false} if it was already present
     * @throws IllegalArgumentException if {@code item} is {@code null}
     */
    public boolean add(E item) {
        if (item == null) throw new IllegalArgumentException("item is null");

        if (root == null) {
            root = new Node<>(item);
            size = 1;
            return true;
        }

        Node<E> curr = root;
        while (true) {
            int cmp = item.compareTo(curr.data);
            if (cmp == 0) return false; // no duplicates
            if (cmp < 0) {
                if (curr.left == null) {
                    curr.left = new Node<>(item);
                    size++;
                    return true;
                }
                curr = curr.left;
            } else {
                if (curr.right == null) {
                    curr.right = new Node<>(item);
                    size++;
                    return true;
                }
                curr = curr.right;
            }
        }
    }

    /**
     * Checks whether the tree contains the provided object.
     *
     * @param o object to search for
     * @return {@code true} if present; otherwise {@code false}
     * @throws NullPointerException if {@code o} is {@code null}
     */
    public boolean contains(Object o) {
        //if (o == null) return false;
        if (o == null) throw new NullPointerException();

        final E item;
        try {
            E cast = (E) o;
            item = cast;
        } catch (ClassCastException ex) {
            return false;
        }

        Node<E> curr = root;
        while (curr != null) {
            final int cmp;
            try {
                cmp = item.compareTo(curr.data);
            } catch (ClassCastException ex) {
                return false;
            }
            if (cmp == 0) return true;
            curr = (cmp < 0) ? curr.left : curr.right;
        }
        return false;
    }

    /**
     * Removes an item from the tree if it exists.
     *
     * @param item element to remove
     * @return {@code true} if the element was removed; otherwise {@code false}
     * @throws IllegalArgumentException if {@code item} is {@code null}
     */
    public boolean remove(E item) {
        if (item == null) throw new IllegalArgumentException("item is null");
        boolean[] removed = new boolean[] { false };
        root = remove(root, item, removed);
        if (removed[0]) size--;
        return removed[0];
    }

    /**
     * Internal recursive helper to remove a node matching the given item.
     *
     * @param node  current subtree root
     * @param item  element to remove
     * @param removed flag to indicate successful removal
     * @return updated subtree root after removal
     */
    private Node<E> remove(Node<E> node, E item, boolean[] removed) {
        if (node == null) return null;

        int cmp = item.compareTo(node.data);
        if (cmp < 0) {
            node.left = remove(node.left, item, removed);
        } else if (cmp > 0) {
            node.right = remove(node.right, item, removed);
        } else {
            removed[0] = true;

            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            // two children: replace with inorder successor (min of right subtree)
            Node<E> succParent = node;
            Node<E> succ = node.right;
            while (succ.left != null) {
                succParent = succ;
                succ = succ.left;
            }
            node.data = succ.data;

            // delete successor node (without touching 'removed' / size again)
            if (succParent == node) {
                succParent.right = succ.right;
            } else {
                succParent.left = succ.right;
            }
        }
        return node;
    }

    /**
     * Returns the in-order element at the specified 0-based index.
     *
     * @param index position within in-order traversal
     * @return element located at the given index
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index: " + index + ", size: " + size);
        }

        Deque<Node<E>> st = new ArrayDeque<>();
        Node<E> curr = root;
        int seen = 0;

        while (curr != null || !st.isEmpty()) {
            while (curr != null) {
                st.push(curr);
                curr = curr.left;
            }
            Node<E> node = st.pop();
            if (seen == index) return node.data;
            seen++;
            curr = node.right;
        }
        throw new IllegalStateException("Traversal failed");
    }

    /**
     * Retrieves the smallest element in the tree.
     *
     * @return minimum element
     * @throws NoSuchElementException if the tree is empty
     */
    public E first() {
        if (root == null) throw new NoSuchElementException();
        Node<E> curr = root;
        while (curr.left != null) curr = curr.left;
        return curr.data;
    }

    /**
     * Retrieves the largest element in the tree.
     *
     * @return maximum element
     * @throws NoSuchElementException if the tree is empty
     */
    public E last() {
        if (root == null) throw new NoSuchElementException();
        Node<E> curr = root;
        while (curr.right != null) curr = curr.right;
        return curr.data;
    }

    /**
     * Finds the greatest element less than or equal to the given key.
     *
     * @param key search key
     * @return floor element, or {@code null} if none exists
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    public E floor(E key) {
        if (key == null) throw new IllegalArgumentException("key is null");
        Node<E> curr = root;
        E ans = null;
        while (curr != null) {
            int cmp = key.compareTo(curr.data);
            if (cmp == 0) return curr.data;
            if (cmp < 0) {
                curr = curr.left;
            } else {
                ans = curr.data;
                curr = curr.right;
            }
        }
        return ans;
    }

    /**
     * Finds the smallest element greater than or equal to the given key.
     *
     * @param key search key
     * @return ceiling element, or {@code null} if none exists
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    public E ceiling(E key) {
        if (key == null) throw new IllegalArgumentException("key is null");
        Node<E> curr = root;
        E ans = null;
        while (curr != null) {
            int cmp = key.compareTo(curr.data);
            if (cmp == 0) return curr.data;
            if (cmp < 0) {
                ans = curr.data;
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return ans;
    }

    /**
     * Finds the greatest element strictly less than the given key.
     *
     * @param key search key
     * @return lower element, or {@code null} if none exists
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    public E lower(E key) {
        if (key == null) throw new IllegalArgumentException("key is null");
        Node<E> curr = root;
        E ans = null;
        while (curr != null) {
            int cmp = key.compareTo(curr.data);
            if (cmp <= 0) {
                curr = curr.left;
            } else {
                ans = curr.data;
                curr = curr.right;
            }
        }
        return ans;
    }

    /**
     * Finds the smallest element strictly greater than the given key.
     *
     * @param key search key
     * @return higher element, or {@code null} if none exists
     * @throws IllegalArgumentException if {@code key} is {@code null}
     */
    public E higher(E key) {
        if (key == null) throw new IllegalArgumentException("key is null");
        Node<E> curr = root;
        E ans = null;
        while (curr != null) {
            int cmp = key.compareTo(curr.data);
            if (cmp < 0) {
                ans = curr.data;
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        return ans;
    }

    /**
     * Provides an inorder iterator over the tree.
     *
     * @return inorder iterator
     */
    public Iterator<E> iterator() {
        return new InOrderIterator<>(root);
    }

    /**
     * Returns an inorder iterator (alias of {@link #iterator()}).
     *
     * @return inorder iterator
     */
    public Iterator<E> inorderIterator() {
        return iterator();
    }

    /**
     * Builds a preorder iterator over the tree.
     *
     * @return preorder iterator
     */
    public Iterator<E> preorderIterator() {
        return new PreIterator<>(root);
    }

    /**
     * Builds a postorder iterator over the tree.
     *
     * @return postorder iterator
     */
    public Iterator<E> postorderIterator() {
        return new PostIterator<>(root);
    }

    /**
     * Iterator implementation for inorder traversal.
     *
     * @param <E> element type
     */
    private static class InOrderIterator<E> implements Iterator<E> {
        private final Stack<Node<E>> st = new Stack<>();

        /**
         * Prepare stack with the leftmost path from root.
         *
         * @param root traversal root
         */
        public InOrderIterator(Node<E> root) {
            pushLeft(root);
        }

        /**
         * Push all left children for continued traversal.
         *
         * @param n node to descend from
         */
        private void pushLeft(Node<E> n) {
            while (n != null) {
                st.push(n);
                n = n.left;
            }
        }

        /**
         * Determines if more nodes remain in the traversal.
         *
         * @return {@code true} if another element exists; otherwise {@code false}
         */
        @Override
        public boolean hasNext() {
            return !st.isEmpty();
        }

        /**
         * Visits the next node in inorder sequence.
         *
         * @return next element in traversal
         * @throws NoSuchElementException if no elements remain
         */
        @Override
        public E next() {
            if (!hasNext()) throw new NoSuchElementException();
            Node<E> n = st.pop();
            if (n.right != null) pushLeft(n.right);
            return n.data;
        }
    }

    /**
     * Iterator implementation for preorder traversal.
     *
     * @param <E> element type
     */
    private static class PreIterator<E> implements Iterator<E> {
        private final Stack<Node<E>> st = new Stack<>();

        /**
         * Starts preorder traversal from the provided root.
         *
         * @param root traversal root
         */
        public PreIterator(Node<E> root) {
            if (root != null) st.push(root);
        }

        /**
         * Checks if more nodes are queued.
         *
         * @return {@code true} if traversal has more elements; otherwise {@code false}
         */
        public boolean hasNext() {
            return !st.isEmpty();
        }

        /**
         * Returns the next node in preorder order.
         *
         * @return next element in traversal
         * @throws NoSuchElementException if traversal is exhausted
         */
        public E next() {
            if (!hasNext()) throw new NoSuchElementException();
            Node<E> n = st.pop();
            if (n.right != null) st.push(n.right);
            if (n.left != null) st.push(n.left);
            return n.data;
        }
    }

    /**
     * Iterator implementation for postorder traversal.
     *
     * @param <E> element type
     */
    private static class PostIterator<E> implements Iterator<E> {
        private final Stack<Node<E>> out = new Stack<>();

        /**
         * Prepares a postorder traversal list using two stacks.
         *
         * @param root traversal root
         */
        public PostIterator(Node<E> root) {
            if (root == null) return;
            Stack<Node<E>> st = new Stack<>();
            st.push(root);
            while (!st.isEmpty()) {
                Node<E> n = st.pop();
                out.push(n);
                if (n.left != null) st.push(n.left);
                if (n.right != null) st.push(n.right);
            }
        }

        /**
         * Confirms whether traversal output remains.
         *
         * @return {@code true} if more elements are available; otherwise {@code false}
         */
        public boolean hasNext() {
            return !out.isEmpty();
        }

        /**
         * Pops the next node in postorder sequence.
         *
         * @return next element in traversal
         * @throws NoSuchElementException if traversal is exhausted
         */
        public E next() {
            if (!hasNext()) throw new NoSuchElementException();
            return out.pop().data;
        }
    }



    /**
     * Returns the tree contents in-order using list notation. Empty tree is "[]".
     *
     * @return string representation of the tree
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Determines structural equality with another BST.
     *
     * @param obj other object to compare
     * @return {@code true} if structurally equal; otherwise {@code false}
     */
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BST<?> other)) return false;
        if (this.size != other.size) return false;
        return equalsNodes(this.root, other.root);
    }

    /**
     * Compares two nodes recursively for structural equality.
     *
     * @param a first node
     * @param b second node
     * @return {@code true} if both subtrees are equal; otherwise {@code false}
     */
    private boolean equalsNodes(Node<E> a, Node<?> b) {
        if (a == null || b == null) return a == b;
        try {
            if (a.data.compareTo((E) b.data) != 0) return false;
        } catch (ClassCastException ex) {
            return false;
        }
        return equalsNodes(a.left, b.left) && equalsNodes(a.right, b.right);
    }

    /**
     * Computes the hash code for the entire tree.
     *
     * @return hash code for the tree
     */
    public int hashCode() {
        return hashNode(root);
    }

    /**
     * Computes a combined hash for the subtree.
     *
     * @param n subtree root
     * @return hash code for the subtree
     */
    private int hashNode(Node<E> n) {
        if (n == null) return 0;
        int h = 1;
        h = 31 * h + (n.data == null ? 0 : n.data.hashCode());
        h = 31 * h + hashNode(n.left);
        h = 31 * h + hashNode(n.right);
        return h;
    }

    /**
     * Returns a multi-line, human-readable tree representation. The right subtree
     * is printed first (on top), followed by the node, then the left subtree. Each
     * depth level indents by four spaces.
     *
     * @return pretty-printed tree representation
     */
    public String toStringTreeFormat() {
        StringBuilder sb = new StringBuilder();
        toStringTreeFormat(root, 0, sb);
        return sb.toString();
    }

    /**
     * Helper to format a subtree with indentation.
     *
     * @param node  current node to format
     * @param depth indentation depth
     * @param sb    builder collecting the formatted output
     */
    private void toStringTreeFormat(Node<E> node, int depth, StringBuilder sb) {
        if (node == null) return;
        toStringTreeFormat(node.right, depth + 1, sb);
        for (int i = 0; i < depth; i++) sb.append("    ");
        sb.append(node.data).append("\n");
        toStringTreeFormat(node.left, depth + 1, sb);
    }
}

