package util;

/**
 * Implicitly a 2D Integer Vector.
 * Quick and dirty.
 */

public record Vector2D(int x, int y) {

    public Vector2D rotate90() {
        return new Vector2D(-this.y, this.x);
    }

    public Vector2D add(Vector2D other) {
        return new Vector2D(this.x + other.x, this.y + other.y);
    }

    public static void test() {
        testRotation(new Vector2D(0,0), new Vector2D(5,0));
    }

    private static void testRotation(Vector2D a1, Vector2D d) {
        System.out.println("a1:" + a1 + ",d:" + d);
        var a2 = a1.add(d);
        d = d.rotate90();
        System.out.println("a2:" + a2 + ",d:" + d);
        var a3 = a2.add(d);
        d = d.rotate90();
        System.out.println("a3:" + a3 + ",d:" + d);
        var a4 = a3.add(d);
        d = d.rotate90();
        System.out.println("a4:" + a4 + ",d:" + d);
        System.out.println("a1.equals(a4)=" + a1.equals(a4));
        var a5 = a4.add(d);
        d = d.rotate90();
        System.out.println("a5:" + a5 + ",d:" + d);
        System.out.println("a1.equals(a5)=" + a1.equals(a5));
    }

    public String toString() {
        return "Vector2D:{(x=%d,y=%d)}".formatted(x,y);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Vector2D other) {
            return other.x == this.x && other.y == this.y;
        }
        return false;
    }

}
