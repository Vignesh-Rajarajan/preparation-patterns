package patterns.trees;

/**
 * Generic tree contract with insert, delete, traverse, getMax, getMin and isEmpty.
 */
public interface Tree<T extends Comparable<T>> {

    Tree<T> insert(T data);

    void delete(T data);

    void traverse();

    T getMax();

    T getMin();

    boolean isEmpty();

}