package nl.anthyrst;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Day1Test {

    @Test
    void testPartOne() {
        Day1 day1 = new Day1();

        var test = day1.parse("test.txt");

        var result = day1.part_one(test);

        int expected = 8;

        assertEquals(expected, result);
    }
}
