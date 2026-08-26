package mashaelproject;

public class NumberBox<T extends Number> {

    private T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }

    public double add(T number1, T number2) {
        return number1.doubleValue() + number2.doubleValue();
    }
}
