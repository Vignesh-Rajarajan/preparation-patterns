package internals.structures;

import java.util.ArrayList;
import java.util.List;

/**
 * PROBLEM   : Spatial index: store points and answer "which points are in this rectangle?"
 *             (find drivers near a rider, map tiles, collision detection).
 * IDEA      : A region quadtree. Each node covers a rectangle and holds up to CAPACITY points.
 *             On overflow it splits into 4 equal quadrants (NW, NE, SW, SE) and pushes its
 *             points down into them.
 * QUERY     : prune every subtree whose rectangle does not intersect the query, then check
 *             the points in the leaves that are left. Cost is about O(log n + k) for well-spread data.
 * BOUNDARY  : intervals are half-open, [minX, maxX) and [minY, maxY), so a point on a
 *             split line belongs to exactly one child.
 * PITFALL   : many identical points never separate, however often you split, so stop at
 *             MAX_DEPTH and let that leaf grow past CAPACITY.
 * FOLLOW-UP : Uber H3 (hexagons), Google S2 or geohash for distributed indexes. A k-d tree for
 *             nearest-neighbour queries. An R-tree for rectangles rather than points.
 */
public class QuadTree<T> {

    public record Point<T>(double x, double y, T value) {
    }

    public record Rect(double minX, double minY, double maxX, double maxY) {
        boolean contains(double x, double y) {
            return x >= minX && x < maxX && y >= minY && y < maxY;
        }

        boolean intersects(Rect o) {
            return o.minX < maxX && o.maxX > minX && o.minY < maxY && o.maxY > minY;
        }
    }

    static final int CAPACITY = 4;
    static final int MAX_DEPTH = 16;

    private final Rect bounds;
    private final int depth;
    private final List<Point<T>> points = new ArrayList<>();
    private QuadTree<T>[] children; // null while this node is a leaf

    public QuadTree(Rect bounds) {
        this(bounds, 0);
    }

    private QuadTree(Rect bounds, int depth) {
        this.bounds = bounds;
        this.depth = depth;
    }

    /** Returns false if the point lies outside this tree's bounds. */
    public boolean insert(double x, double y, T value) {
        return insert(new Point<>(x, y, value));
    }

    private boolean insert(Point<T> p) {
        if (!bounds.contains(p.x(), p.y())) return false;
        if (children == null) {
            if (points.size() < CAPACITY || depth == MAX_DEPTH) {
                points.add(p);
                return true;
            }
            split();
        }
        for (QuadTree<T> c : children) if (c.insert(p)) return true;
        throw new IllegalStateException("unreachable: the quadrants cover the parent");
    }

    public List<Point<T>> query(Rect range) {
        List<Point<T>> out = new ArrayList<>();
        query(range, out);
        return out;
    }

    private void query(Rect range, List<Point<T>> out) {
        if (!bounds.intersects(range)) return;
        for (Point<T> p : points) if (range.contains(p.x(), p.y())) out.add(p);
        if (children != null) for (QuadTree<T> c : children) c.query(range, out);
    }

    public int size() {
        int n = points.size();
        if (children != null) for (QuadTree<T> c : children) n += c.size();
        return n;
    }

    int depth() {
        int d = 0;
        if (children != null) for (QuadTree<T> c : children) d = Math.max(d, 1 + c.depth());
        return d;
    }

    @SuppressWarnings("unchecked")
    private void split() {
        double mx = (bounds.minX() + bounds.maxX()) / 2, my = (bounds.minY() + bounds.maxY()) / 2;
        children = new QuadTree[]{
                new QuadTree<>(new Rect(bounds.minX(), bounds.minY(), mx, my), depth + 1),
                new QuadTree<>(new Rect(mx, bounds.minY(), bounds.maxX(), my), depth + 1),
                new QuadTree<>(new Rect(bounds.minX(), my, mx, bounds.maxY()), depth + 1),
                new QuadTree<>(new Rect(mx, my, bounds.maxX(), bounds.maxY()), depth + 1),
        };
        for (Point<T> p : points) insert(p);
        points.clear();
    }
}
