package org.example.shape;

import static org.junit.jupiter.api.Assertions.*;

import org.example.shape.exceptions.InvalidDimensionException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

class RectangleTest {

    @ParameterizedTest(name = "Should return area as {2} when length is {0} and breadth is {1}")
    @MethodSource("areaProvider")
    void testArea(double l, double b, double expected) {
        Rectangle rect = new Rectangle(l, b);
        assertEquals(expected, rect.area(), 1e-9);
    }

    static Stream<Arguments> areaProvider() {
        return Stream.of(
                Arguments.of(2.0, 3.0, 6.0),
                Arguments.of(5.5, 4.0, 22.0),
                Arguments.of(1.2, 1.2, 1.44)
        );
    }

    @ParameterizedTest(name = "Should return perimeter as {2} when length is {0} and breadth is {1}")
    @MethodSource("perimeterProvider")
    void testPerimeter(double l, double b, double expected) {
        Rectangle rect = new Rectangle(l, b);
        assertEquals(expected, rect.perimeter(), 1e-9);
    }

    static Stream<Arguments> perimeterProvider() {
        return Stream.of(
                Arguments.of(2.0, 3.0, 10.0),
                Arguments.of(5.5, 4.0, 19.0),
                Arguments.of(1.2, 1.2, 4.8)
        );
    }

    @ParameterizedTest(name = "Should throw InvalidDimensionException when length is {0} and breadth is {1}")
    @MethodSource("invalidDimensionProvider")
    void testInvalidDimension(double l, double b) {
        assertThrows(InvalidDimensionException.class, () -> {
            new Rectangle(l, b);
        });
    }

    static Stream<Arguments> invalidDimensionProvider() {
        return Stream.of(
                Arguments.of(-2.0, 3.0),
                Arguments.of(2.0, -3.0),
                Arguments.of(0.0, 5.0)
        );
    }
}
