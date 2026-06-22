package week_8;

public class Box<T> {

    // Private field
    private T item;

    // Constructor
    public Box(T item) {
        this.item = item;
    }

    // Getter method
    public T getItem() {
        return item;
    }
}