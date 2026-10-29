package ua.opnu;
import java.util.Arrays;
import java.util.function.Predicate;
public class task3 {
    static int[] filterTwo(int[] numbers, Predicate<Integer> first, Predicate<Integer> second) {
        int[] result = new int[numbers.length];
        int count = 0;
        for (int number : numbers) {
            if (first.test(number) && second.test(number)) {
                result[count] = number;
                count++;
            }
        }
        return Arrays.copyOf(result, count);
    }
}
