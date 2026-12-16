package nl.anthyrst;
import nl.anthyrst.util.InputReader;

import java.nio.charset.StandardCharsets;
import java.util.*;

public class Day2 {

    private static String waypoints = "roygbv";

    static void main() {
        Day2 day2 = new Day2();

        var input = parse("input.txt");
        Map<String, Integer> lookUpTable = PopulateLookUp("roygbv");

        var result_one = day2.part_one(input, lookUpTable);
        System.out.println("Result one: " + result_one);
    }

    public static String parse(String filename) {
        // TXT Read into string,
        String text = InputReader.read(Day2.class, filename);
        //return new ArrayList<>(text.lines().map(s -> Integer.parseInt(s)).toList());
        return text;
    }

    public static int CountWaypoints(String route)
    {
        var waypointA = route.substring(0, 1);
        var waypointB = route.substring(1, 2);

        var counter = 0;
        boolean startCount = false;

        for (int i = 0; i < waypoints.length(); i++) {
            var current = waypoints.substring(i, i + 1);

            // Start walking after finding waypointA once
            if (!startCount && waypointA.equals(current)) {
                startCount = true;
                if (i == waypoints.length() - 1) {
                    i = -1;
                }
                continue;
            }

            // Count each step until hitting waypointB
            if (startCount) {
                counter++;
                if (waypointB.equals(current)) {
                    return counter;
                }
            }

            // Wrap around the cycle
            if (i == waypoints.length() - 1) {
                i = -1;
            }
        }
        return -1;
    }

    public static Map<String, Integer> PopulateLookUp(String colourRoute){

        Map<String, Integer> map = new HashMap<>();

        for (int c = 0 ; c < colourRoute.length() ; c++)
        {
            for (int b = 0; b < colourRoute.length(); b++)
            {
                String charA = colourRoute.substring(c, c+1);
                String charB = colourRoute.substring(b, b+1);

                String _route = charA + charB;
                int distance = CountWaypoints(_route);

                //lookup table puttin'
                map.put(_route, distance);
            }
        }

        return map;
    }

    public int part_one(String input, Map<String, Integer> map) {
        String current = waypoints.substring(0, 1);
        int total = 0;

        for (int i = 0; i < input.length(); i++) {
            String next = input.substring(i, i + 1);
            total += map.get(current + next);
            current = next;
        }

        return total;
    }


    public int part_two(String input) {


        return 0;
    }
}
