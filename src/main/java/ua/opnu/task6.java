package ua.opnu;
import java.util.function.Function;

public class task6 {
    Function<Integer, Integer> powTwo = n -> {
        return (int) Math.pow(2, n);
    };
    public void main(String[] args) {
        int[] numbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        for (int number : numbers) {
            System.out.println(number + " - " + powTwo.apply(number));
        }
    }
}
