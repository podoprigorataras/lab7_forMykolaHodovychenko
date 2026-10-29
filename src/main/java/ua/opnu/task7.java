package ua.opnu;
import java.util.Arrays;
import java.util.function.Function;

public class task7 {
    static String[] stringify(int[] numbers, Function<Integer,String> converter) {
        String[] result = new String[numbers.length];
        for (int i = 0; i < numbers.length; i++) {
            result[i] = converter.apply(numbers[i]);
        }
        return result;
    }
    Function<Integer,String> numberToWord = n -> {
        return switch (n) {
            case 0 -> "ноль";
            case 1 -> "один";
            case 2 -> "два";
            case 3 -> "три";
            case 4 -> "четыре";
            case 5 -> "пять";
            case 6 -> "шесть";
            case 7 -> "семь";
            case 8 -> "восемь";
            case 9 -> "девять";
            default -> throw new IllegalArgumentException(
                    "Число должно быть от 0 до 9"
            );
        };
    };
    public void main(String[] args) {
        int[] numbers = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        String[] words = stringify(numbers, numberToWord);
        System.out.println(Arrays.toString(words));
    }
}
