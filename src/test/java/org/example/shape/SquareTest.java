package org.example.shape;

import static org.junit.jupiter.api.Assertions.*;

import org.example.shape.exceptions.InvalidDimensionException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

class ShapeTest {

    @ParameterizedTest(name = "Should return area as {1} when side length is {0}")
    @MethodSource("areaProvider")
    void testArea(double side, double expected) {
        Shape square = new Square(side);
        assertEquals(expected, square.area(), 1e-9);
    }

    static Stream<Arguments> areaProvider() {
        return Stream.of(
                Arguments.of(2.0, 4.0),
                Arguments.of(1.2, 1.44)
        );
    }

    @ParameterizedTest(name = "Should return perimeter as {1} when side length is {0}")
    @MethodSource("perimeterProvider")
    void testPerimeter(double side, double expected) {
        Shape square = new Square(side);
        assertEquals(expected, square.perimeter(), 1e-9);
    }

    static Stream<Arguments> perimeterProvider() {
        return Stream.of(
                Arguments.of(2.0, 8.0),
                Arguments.of(1.2, 4.8)
        );
    }

    @ParameterizedTest(name = "Should throw InvalidDimensionException when side length is {0}")
    @MethodSource("invalidDimensionProvider")
    void testInvalidDimension(double side) {
        assertThrows(InvalidDimensionException.class, () -> {
            new Square(side);
        });
    }
    static Stream<Arguments> invalidDimensionProvider() {
        return Stream.of(
                Arguments.of(-2.0),
                Arguments.of(0.0)
        );
    }
}
