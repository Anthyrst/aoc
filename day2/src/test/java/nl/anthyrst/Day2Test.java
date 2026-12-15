package nl.anthyrst;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day2Test {

    @Test
    void testWaypointCounting() {
        int distance = Day2.CountWaypoints(Map.of(), "or");

        assertEquals(5, distance);
    }

    @Test
    void testPartOne() {
        Day2 Day2 = new Day2();

        var obbvb = Day2.parse("obbvb");
        var roygbv = Day2.parse("roygbv");
        var vbgyor = Day2.parse("vbgyor");
        var vvvvvv = Day2.parse("vvvvvv");
        var test = Day2.parse("test.txt");
        var result = Day2.part_one(roygbv);
        int expected = 11;

        assertEquals(expected, result);
    }

    @Test
    void testPartTwo() {
        Day2 Day2 = new Day2();

        var test = Day2.parse("test.txt");
        var result = Day2.part_two(test);
        int expected = 100;

        assertEquals(expected, result);
    }
}
