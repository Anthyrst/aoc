package nl.anthyrst;
import nl.anthyrst.util.InputReader;

import java.nio.charset.StandardCharsets;
import java.util.*;

public class Day2 {

    static void main() {
        Day2 day2 = new Day2();

        var input = parse("input.txt");
        Map<String, Integer> map = new HashMap<>(PopulateLookUp(input));
        //Simple right??
        //Make a list/map of colours


        //for every new found path (key) note the distance (value) if known
        //  if NOT known, write tests to find out.
        // Once usable solution 'key' for distances of all possible paths
        // put in map and solve the input.
        //

        int result_one = day2.part_one(input);
        System.out.println("Result one: " + result_one);

        int result_two = day2.part_two(input);
        System.out.println("Result two: " + result_two);
    }

    public static String parse(String filename) {
        // TXT Read into string,
        String text = InputReader.read(Day2.class, filename);
        //return new ArrayList<>(text.lines().map(s -> Integer.parseInt(s)).toList());
        return text;
    }

    public static int CountWaypoints(Map<String, Integer> map, String route)
    {
        var waypointA = route.substring(0, 1);
        var waypointB = route.substring(1,2);
        String waypoints = "roygbv";

        var counter = -1;
        boolean startCount = false;

        for (int i = 0; i < waypoints.length(); i++)
        {
            var current = waypoints.substring(i, i+1);

            if(waypointA.equals(current))
            {
                startCount = true;
            }

            if(startCount)
            {
                counter++;
                if(waypointB.equals(current) || counter > 10) {
                    startCount = false;
                    return counter;
                }
            }
            if (i == waypoints.length()-1)
                i=-1;
        }
        return -1;
    }

    public static Map<String, Integer> PopulateLookUp(String input){

        Map<String, Integer> map = new HashMap<>();

        String colourRoute = "";

        var mapSize = 36;
        for (int c = 0 ; c < mapSize ; c++)
        {
            if (c + 1 > input.length())
                return map;

            colourRoute = input.substring(c, c+2);
            int distance = CountWaypoints(map, colourRoute);

            //lookup table puttin'
            map.put(colourRoute, distance);
        }

        return map;
    }

    public int part_one(String input) {

        return 0;
    }

    public int part_two(String input) {


        return 0;
    }
}
