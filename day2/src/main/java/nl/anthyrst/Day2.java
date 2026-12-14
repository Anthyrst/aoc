package nl.anthyrst;
import nl.anthyrst.util.InputReader;

import java.nio.charset.StandardCharsets;
import java.util.*;

public class Day2 {

    static void main() {
        Day2 day2 = new Day2();

        var input = parse("input.txt");
        Map<String, Integer> map = new HashMap<>(CountWaypoints(input));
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

    public static int CountWaypoints(String input)
    {
        var output = 0;
        String waypoints = "roygbv";





        return output;
    }

    public int LookupCount (String route)
    {

    }





    public Map<String, Integer> MeasureRoutes (String input){

        Map<String, Integer> map = new HashMap<>();
        var output = map;

        String colourRoute = "";
        if (c + 1 < input.length())
            return output;

        for (int c = 0 ; c < input.length() ; c++)
        {
            colourRoute = input.substring(c, c+2);
        }
        //lookup table check:
        int distance =
        map.put(colourRoute, 0);

        return output;
    }

    public int part_one(String input) {

        int answer = 1;
        int maxPositions = 3;
        for (int position = 0; position < maxPositions ; position++) {
            int value = getSortedPosition(input, position, true);
            answer = answer*value;
        }

        System.out.println(answer);
        return answer;
    }

    public int part_two(String input) {

        int answerTwo = 1;
        int maxPositions = 3;
        for (int position = 0; position < maxPositions ; position++) {
            int value = getSortedPosition(input, position, false);
            answerTwo = answerTwo*value;
        }

        System.out.println(answerTwo);
        return answerTwo;
    }
}
