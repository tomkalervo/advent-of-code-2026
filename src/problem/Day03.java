/**
 * Author: Tom Karlsson
 * Date: 2026-12-29
 *
 * This code is not intended to be used in any other form than to solve advent of code problems.
 */

package problem;
import java.util.stream.Stream;
import java.util.List;
import java.util.ArrayList;
import util.*;

/**
 * Split into two logic sections, one for each part.
 * First part straight forward, find two horizontal points carrying trees. Use these points as the top corners of a square, then check all corners.
 * Second part uses linear algebra.
 * Find first point with a tree. Search bottom right part of the map for any point carrying a tree.
 * This gives a point and a directional vector that is used to move and rotate around the map to check if we have four valid corners with trees.
 */

public final class Day03 {
    private static final char TREE = '#';
    private final int width;
    private final int height;
    private final List<String> map;

    private Day03(List<String> map) {
        this.width = map.getFirst().length();
        this.height = map.size();
        this.map = map;
    }

    public static String run(Stream<String> in) {
        Day03 solver = new Day03(in.toList());

        return "Part 1:" + solver.countSquares()
            + "\nPart 2:" + solver.countRotatedSquares();
    }

    // --- PART 1 ---

    private int countSquares() {
        int squares = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width-1; x++) {
                if (treeAt(x,y)) squares += countFrom(x,y);
            }
        }

        return squares;
    }

    private int countFrom(int x, int y) {
        List<Integer> distancesToCheck = new ArrayList<>();
        int distance = 1;
        while (x + distance < width) {
            if (treeAt(x + distance,y)) distancesToCheck.add(distance);
            distance++;
        }

        return distancesToCheck.stream().mapToInt(d -> validSquareWithDistance(x,y,d) ? 1 : 0).sum();
    }

    private boolean validSquareWithDistance(int x, int y, int distance) {
        int dx = x+distance;
        int dy = y+distance;
        if (dx >= width) return false;
        if (dy >= height) return false;
        return treeAt(x,y) && treeAt(dx,y) && treeAt(x,dy) && treeAt(dx, dy);
    }

    private boolean treeAt(int x, int y) {
        return TREE == map.get(y).charAt(x);
    }

    // --- PART 2 ---

    private int countRotatedSquares() {
        int squares = 0;
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width-1; x++) {
                if (treeAt(x,y)) squares += countRotatedFrom(new Vector2D(x,y));
            }
        }

        return squares;
    }

    private int countRotatedFrom(Vector2D point) {
        int squares = 0;
        for (int y = point.y(); y < height-1; y++) {
            for (int x = point.x()+1; x < width; x++) {
                if (treeAt(x,y)) {
                    squares += validRotatedSquare(point, new Vector2D(x-point.x(),y-point.y())) ? 1 : 0;
                }
            }
        }
        return squares;
    }

    private boolean validRotatedSquare(Vector2D point, Vector2D direction) {
        Vector2D nextPoint = point.add(direction);
        do {
            if (!validPoint(nextPoint)) return false;
            if (!treeAt(nextPoint)) return false;

            direction = direction.rotate90();
            nextPoint = nextPoint.add(direction);
        } while(!nextPoint.equals(point));

        return true;
    }

    private boolean validPoint(Vector2D point) {
        return point.x() >= 0 && point.x() < width && point.y() >= 0 && point.y() < height;
    }

    private boolean treeAt(Vector2D p) {
        return treeAt(p.x(), p.y());
    }

}
