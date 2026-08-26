package mashaelproject;

import java.util.List;
import java.util.Arrays;

class PrintableList<T> {
    private List<T> list;

    public PrintableList(T[] items) {
        list = Arrays.asList(items);
    }

    public List<T> getList() {
        return list;
    }

    public void printItems() {
        for (T item : list) {
            System.out.println(item);
        }
    }
}

class NumberBox<T extends Number> {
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

public class App {

    public static void printList(List<?> list) {
        for (Object item : list) {
            System.out.println(item);
        }
    }

    public static double sumNumbers(List<? extends Number> list) {
        double sum = 0;

        for (Number number : list) {
            sum += number.doubleValue();
        }

        return sum;
    }

    public static void main(String[] args) {

       
        String[] names = {"Ahmed", "Sara", "Ali", "Mona"};

        PrintableList<String> stringList = new PrintableList<>(names);

        System.out.println("String List:");
        stringList.printItems();

     
        Integer[] numbers = {10, 20, 30, 40, 50};

        PrintableList<Integer> integerList = new PrintableList<>(numbers);

        System.out.println("\nInteger List:");
        integerList.printItems();

        
        NumberBox<Integer> integerBox = new NumberBox<>();

        integerBox.setItem(10);

        System.out.println("\nInteger item: " + integerBox.getItem());
        System.out.println("Integer sum: " + integerBox.add(10, 20));

      
        NumberBox<Double> doubleBox = new NumberBox<>();

        doubleBox.setItem(10.5);

        System.out.println("Double item: " + doubleBox.getItem());
        System.out.println("Double sum: " + doubleBox.add(10.5, 20.5));

     
        List<String> nameList = Arrays.asList("Ahmed", "Sara", "Ali");

        System.out.println("\nUsing printList:");
        printList(nameList);

       
        List<Integer> integerNumbers = Arrays.asList(10, 20, 30);

        System.out.println("Integer list sum: " + sumNumbers(integerNumbers));

      
        List<Double> decimalNumbers = Arrays.asList(10.5, 20.5, 30.5);

        System.out.println("Double list sum: " + sumNumbers(decimalNumbers));
    }
}
