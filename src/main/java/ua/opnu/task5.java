package ua.opnu;
import java.util.function.Predicate;
import java.util.function.Consumer;

public class task5 {
    static void process(int[] numbers, Predicate<Integer> first, Consumer<Integer> second) {
        for (int number : numbers) {
            if (first.test(number)) {
                second.accept(number);
            }
        }
    }
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Predicate<Integer> even = x -> x % 3 == 0;
        Consumer<Integer> printSquare = x -> System.out.println(x * x);
        process(numbers, even, printSquare);
    }
}

