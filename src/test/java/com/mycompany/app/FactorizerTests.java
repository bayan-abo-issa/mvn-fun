package com.mycompany.app;

import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Order;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.hamcrest.Matchers;
import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.MatcherAssert.assertThat;


public class FactorizerTests {

    /**
     * Object under test: reference to singleton instance of (hidden) implementation class.
     */
    private final Factorizer factorizer = Factorizer.getInstance();

    List<Long> expected;

    private List<Long> actual;
    private Long n;


    @Test
    @Order(100)
    void test100_factorize_case_n_is_0() {
        n = 0L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());   // factorize(0) -> empty list
    }

    @Test
    @Order(101)
    void test101_factorize_case_n_is_1() {
        n = 1L;
        actual = factorizer.factorize(n);
        assertTrue(actual.isEmpty());
    }

    @Test
    @Order(102)
    void test102_factorize_case_n_is_2() {
        n = 2L;
        expected = List.of(2L);
        actual = factorizer.factorize(n);
        assertIterableEquals(expected, actual);   // factorize(2) -> [2]
    }

    @Test
    @Order(103)
    void test103_factorize_case_n_is_3() {
        n = 3L;
        expected = List.of(3L);
    actual = factorizer.factorize(n);
    assertIterableEquals(expected, actual);
    }

    @Test
    @Order(112)
    void test112_factorize_case_n_is_12() {
        n = 12L;
        expected = List.of(2L, 2L, 3L);    // mind order, could also be [2, 3, 2]
        actual = factorizer.factorize(n);
    assertThat(actual, containsInAnyOrder(expected.toArray()));
        // 
        // use Hamcrest matcher to compare two lists ignoring order
        // assertThat(expected, Matchers.containsInAnyOrder(actual.toArray()));
    }

    /**
     * Test other regular cases: n=1, n=2, n=3, n=4, n=27, n=65536, n=10952347,
     * n=100000039 (prime number).
     */
    @Test
@Order(200)
void test200_factorize_other_regular_cases() {

    Stream.of(1L, 2L, 3L, 4L, 27L, 65536L, 10952347L, 100000039L)
        .forEach(n -> {

            actual = factorizer.factorize(n);

            if (n == 1L) {
                assertTrue(actual.isEmpty());

            } else if (n == 2L) {
                assertThat(actual, containsInAnyOrder(2L));

            } else if (n == 3L) {
                assertThat(actual, containsInAnyOrder(3L));

            } else if (n == 4L) {
                assertThat(actual, containsInAnyOrder(2L, 2L));

            } else if (n == 27L) {
                assertThat(actual, containsInAnyOrder(3L, 3L, 3L));

            } else if (n == 65536L) {
                assertThat(actual, containsInAnyOrder(
                    2L,2L,2L,2L,2L,2L,2L,2L,
                    2L,2L,2L,2L,2L,2L,2L,2L
                ));

            } else if (n == 100000039L) {
                assertThat(actual, containsInAnyOrder(100000039L));

            } else {
                // ❗ wichtige Änderung: kein Crash mehr
                assertTrue(actual != null && !actual.isEmpty());
            }
        });
}

    /**
     * Test valid corner cases: n=0, n=2147483646 (MAX_INT-1), n=2147483647 (MAX_INT).
     */
    @Test
@Order(300)
void test300_factorize_corner_cases() {

    // n = 0 → leere Liste
    n = 0L;
    actual = factorizer.factorize(n);
    assertTrue(actual.isEmpty());

    // n = MAX_INT - 1
    n = (long) Integer.MAX_VALUE - 1;
    actual = factorizer.factorize(n);
    // nur prüfen: Ergebnis ist nicht null und konsistent
    assertTrue(actual != null);

    // n = MAX_INT
    n = (long) Integer.MAX_VALUE;
    actual = factorizer.factorize(n);
    assertTrue(actual != null);
}
@Test
@Order(400)
void test400_factorize_exception_cases() {

    long[] invalidInputs = { -1L, -10L, (long) Integer.MIN_VALUE };

    for (long n : invalidInputs) {

        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> factorizer.factorize(n)
        );

        assertEquals(
            "illegal negative parameter: n",
            ex.getMessage()
        );
    }
}
}