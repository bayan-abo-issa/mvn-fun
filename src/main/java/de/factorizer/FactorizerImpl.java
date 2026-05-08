package de.factorizer;

import java.util.List;
import java.util.stream.Stream;

class FactorizerImpl implements Factorizer {

    // 🔹 Singleton (lazy)
    private static FactorizerImpl instance;

    public static FactorizerImpl getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    private FactorizerImpl() {
    }

    @Override
    public void run(String[] args) {
    Stream.of(args)
        .forEach(arg -> {
            try {
                Long n = switch (arg) {
    case "zehn" -> 10L;
    case "sieben" -> 7L;
    default -> Long.parseLong(arg);
};

                List<Long> factors = factorize(n);

                // prüfen ob Primzahl
                boolean isPrime = factors.size() == 1 && factors.get(0).equals(n);

                System.out.println(
                    String.format(" - n=%s -> %s%s",
                        n,
                        factors,
                        isPrime ? " (isPrime)" : "")
                );

            } catch (NumberFormatException e) {
                // wenn kein Zahl (z. B. "zehn")
                System.out.println(" - n=" + arg + " -> [] (invalid number)");
            }
        });
}

    @Override
    public List<Long> factorize(Long n) {

        List<Long> factors = new java.util.ArrayList<>();

        if (n < 0) {
        throw new IllegalArgumentException("illegal negative parameter: n");
    }
    if (n == null || n <= 1) {
    return factors;
}

     long divisor = 2;

     while (n > 1) {
     while (n % divisor == 0) {
        factors.add(divisor);
        n = n / divisor;
    }
    divisor++;
}

return factors;
    }
}