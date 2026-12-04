import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/******************************************************************************
 *  FastCollinearPoints.java                          *** STUDENT FILE ***
 *
 *  Finds every maximal line segment that connects 4 or more points, using
 *  a sorting-based algorithm that is much faster than brute force.
 *
 *  THE IDEA
 *  Given a point p, decide whether p is part of a set of 4 or more
 *  collinear points:
 *    1. Think of p as the origin.
 *    2. For each other point q, find the slope it makes with p.
 *    3. Sort the other points by the slope they make with p.
 *    4. Check whether any 3 or more ADJACENT points in the sorted order
 *       have equal slopes with p. If so, those points together with p
 *       are collinear.
 *  Repeat for every point p.
 *
 *  REQUIREMENTS
 *  - Include each MAXIMAL line segment exactly once. If 5 points are on a
 *    segment in the order p -> q -> r -> s -> t, include either p -> t or
 *    t -> p (but not both), and do not include sub-segments such as p -> s
 *    or q -> t.
 *  - Unlike BruteCollinearPoints, the input MAY contain 5 or more
 *    collinear points.
 *  - Throw an IllegalArgumentException if the argument to the constructor
 *    is null, if any point in the array is null, or if the argument
 *    contains a repeated point.
 *  - Do NOT mutate the array passed to the constructor. Make a copy.
 *  - segments() must not let the caller change your data (return a copy).
 *
 *  PERFORMANCE
 *  - Time proportional to n^2 log n in the worst case.
 *  - Space proportional to n plus the number of segments returned.
 *
 *  HINT: Arrays.sort() is STABLE for arrays of objects. If you sort the
 *  points by natural order (compareTo) first, and then by slope, the points
 *  with equal slopes stay in natural order. That makes it easy to find a
 *  segment's endpoints and to avoid adding the same segment more than once.
 *
 *  You may only use these methods on Point: compareTo(), slopeTo(),
 *  slopeOrder(), and toString(). You may use java.util.Arrays and
 *  java.util.ArrayList.
 ******************************************************************************/
public class FastCollinearPoints {

    // TODO: add your instance variables here
    ArrayList<LineSegment> found = new ArrayList<LineSegment>();
    /**
     * Finds all maximal line segments containing 4 or more points.
     *
     * @param  points the array of points
     * @throws IllegalArgumentException if points is null, contains null,
     *         or contains a repeated point
     */
    public FastCollinearPoints(Point[] points) {
        // TODO
        if(points == null){throw new IllegalArgumentException("points is null");}
        Point[] pc = new Point[points.length];
        for(int i=0;i< points.length;i++){
            if(points[i]==null){throw new IllegalArgumentException("some point is null");}
            pc[i]=points[i];
        }
        for(int i=0;i< points.length;i++) {
            for (int j = 0; j < points.length; j++) {
                if (i != j && points[i].compareTo(points[j]) == 0) {
                    throw new IllegalArgumentException("Repeated Points");
                }
            }
        }
        Arrays.sort(pc);
        Point[] pcc = pc.clone();
        for(int i=0;i< pc.length;i++) {
            Point p = pc[i];
            Arrays.sort(pcc,p.slopeOrder());
            for(int j=0;j<pcc.length;j++){
                double sl = p.slopeTo(pcc[j]);
                int k=0;
                while(k<pcc.length&&Double.compare(p.slopeTo(pcc[j]),p.slopeTo(pcc[k]))==0){
                    k++;
                }
            }
        }

    }

    /**
     * Returns the number of line segments.
     */
    public int numberOfSegments() {
        // TODO: replace this line with your code
        return found.size();
    }

    /**
     * Returns the line segments, each one exactly once.
     */
    public LineSegment[] segments() {
        // TODO: replace this line with your code
        LineSegment[] arr = new LineSegment[found.size()];
        for(int i =0;i<found.size();i++){
            arr[i] = found.get(i);
        }
        return arr;
    }
}
