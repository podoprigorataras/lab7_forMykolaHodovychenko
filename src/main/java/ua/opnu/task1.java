package ua.opnu;

import java.util.function.Predicate;

public class task1 {
    static void main() {
        Predicate<Integer> isPrime = n -> {
            if (n < 2) {
                return false;
            }
            for (int i = 2; i <= n / i; i++) {
                if (n % i == 0) {
                    return false;
                }
            }
            return true;
        };
    }
}
