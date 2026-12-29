/**
 * Author: Tom Karlsson
 * Date: 2026-12-29
 *
 * This code is not intended to be used in any other form than to solve advent of code problems.
 */
package problem;
import java.util.stream.Stream;
import java.util.stream.IntStream;
import java.util.List;

public final class Day02 {
    private static final String WAYPOINTS = "roygbv";
    private static final char WAYPOINT_START = 'r';
    private static final int TOTAL_DISTANCE = WAYPOINTS.length();

    private Day02() {
    }

    private static int distance(char from, char to) {
        int distance = WAYPOINTS.indexOf(to)-WAYPOINTS.indexOf(from);
        while (distance <= 0) distance += TOTAL_DISTANCE;
        return distance;
    }

    public static String run(Stream<String> in) {
        List<String> programs = in.toList();
        StringBuilder result = new StringBuilder();

        result.append("Part 1 \n");
        for (String program : programs) {
            String route = WAYPOINT_START + program;
            int totalDistance = IntStream.range(0, route.length()-1)
                .map(i -> distance(route.charAt(i), route.charAt(i+1)))
                .sum();
            result.append(route + ":" + totalDistance);
            result.append('\n');
        }

        result.append("Part 2 \n");
        for (String program : programs) {
            int[] occ = new int[WAYPOINTS.length()];
            IntStream.range(0, program.length()).forEach(i -> occ[WAYPOINTS.indexOf(program.charAt(i))]++);

            int current = WAYPOINTS.indexOf(WAYPOINT_START);
            int totalDistance = 0;
            while (anyLeft(occ)) {
                totalDistance += occ[current] * TOTAL_DISTANCE; // drain all occurrences of the current waypoint
                occ[current] = 0;

                if (!anyLeft(occ)) break;

                int next = ((current-1) + TOTAL_DISTANCE) % TOTAL_DISTANCE;
                while(occ[next] == 0) {
                    next = ((next-1) + TOTAL_DISTANCE) % TOTAL_DISTANCE;
                }

                totalDistance += (next - current) > 0 ? next - current : (next - current) + TOTAL_DISTANCE;
                occ[next]--;
                current = next;
            }
            result.append(program + ":" + totalDistance);
            result.append('\n');
        }

        return result.toString();
    }

    private static boolean anyLeft(int[] occ) {
        for (int v : occ) {
            if (v > 0) return true;
        }

        return false;
    }

}
