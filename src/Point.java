public class Point {
    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;

    }

    public boolean equals(Object other) {
        switch (other) {
            case Point p:
                return this.x == p.x && this.y == p.y;
            case null, default:
                return false;

        }
    }



    static void main() {
        Point p1 = new Point(3, 4);
        Point p2 = new Point(3, 4);

        IO.println(p1 == p2);
        IO.println(p1.equals(p2));



    }



}
