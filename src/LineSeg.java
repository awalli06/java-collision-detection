
//LineSeg class implementing CollisionDetector interface extending AbstractElement
public class LineSeg extends AbstractElement implements CollisionDetector {

    //number of LineSeg instances created
    private static int numberofInstances = 0;

    //begin and end points of the line segment
    private final Point begin;
    private final Point end;

    //Original line segment from (0,0) to (1,0), super calls AbstractElement constructor to increment instance counter
    public LineSeg() {
        super();
        this.begin = new Point(0.0f, 0.0f);
        this.end = new Point(1.0f, 0.0f);
        numberofInstances++;
    }

    //Constructor with any begin and end points, super calls AbstractElement constructor to increment instance counter
    public LineSeg(Point begin, Point end) {
        super();
        this.begin = begin;
        this.end = end;
        numberofInstances++;
    }

    //Get methods for begin and end points and number of LineSeg instances
    public Point getBegin() {
        return begin;
    }

    public Point getEnd() {
        return end;
    }

    public static int getNumOfInstances() {
        return numberofInstances;
    }

    /*------------_Collision Detector Code-------------- */

    @Override
    public boolean intersect(Point p) { 

        //Begin coordinates (x1,y1) and end coordinates (x2,y2) of the line segment
        float x1 = begin.getX(), y1 = begin.getY();
        float x2 = end.getX(), y2 = end.getY();

        //Coordinates of the point p
        float px = p.getX(), py = p.getY();

        //Cross product of vectors (p - begin) and (end - begin) to check if point is on the line defined by begin and end
        float cross = (py - y1) * (x2 - x1) - (px - x1) * (y2 - y1);

        // If cross product is not close to zero, point is not on the line
        if (Math.abs(cross) > 1e-6) return false;

        // Check if point p is within the bounds of the line segment, we use <= and >= to include endpoints, with a small tolerance for float errors (1e-6)
        return (px >= Math.min(x1, x2) - 1e-6 && px <= Math.max(x1, x2) + 1e-6 &&
                py >= Math.min(y1, y2) - 1e-6 && py <= Math.max(y1, y2) + 1e-6);
    }

    @Override
    public boolean intersect(LineSeg l) { 

        //Begin and end coordinates of this line segment (x1,y1) to (x2,y2)
        float x1 = begin.getX(), y1 = begin.getY();
        float x2 = end.getX(), y2 = end.getY();

        //Begin and end coordinates of the other line segment (x3,y3) to (x4,y4)
        float x3 = l.getBegin().getX(), y3 = l.getBegin().getY();
        float x4 = l.getEnd().getX(), y4 = l.getEnd().getY();

        //Using line-line intersection formula to find intersection point (px,py). Below denom is the denominator of the formula
        float denom = (x1 - x2) * (y3 - y4) - (y1 - y2) * (x3 - x4);

        // If denom is zero, lines are parallel and do not intersect, as / by zero is undefined and we cannot find intersection point
        if (Math.abs(denom) < 1e-6) return false; // Parallel lines

        // Calculate intersection point (px,py) using the formula and denominator
        float px = ((x1 * y2 - y1 * x2) * (x3 - x4) - (x1 - x2) * (x3 * y4 - y3 * x4)) / denom;
        float py = ((x1 * y2 - y1 * x2) * (y3 - y4) - (y1 - y2) * (x3 * y4 - y3 * x4)) / denom;

        // Check if the intersection point (px,py) is within the bounds of both line segments, with a small tolerance for float errors we use <= and >= to include endpoints
        boolean withThis = (px >= Math.min(x1, x2) - 1e-6 && px <= Math.max(x1, x2) + 1e-6 &&
                            py >= Math.min(y1, y2) - 1e-6 && py <= Math.max(y1, y2) + 1e-6);

        //Checking for the other line segment same as above                    
        boolean withOther = (px >= Math.min(x3, x4) - 1e-6 && px <= Math.max(x3, x4) + 1e-6 &&
                             py >= Math.min(y3, y4) - 1e-6 && py <= Math.max(y3, y4) + 1e-6);

        //If both line segments contain the intersection point, they intersect
        return withThis && withOther;
    }

    @Override
    public boolean intersect(Circle c) { 

        //Center of the circle 
        Point center = c.getCenter();

        //Cx and Cy are the center coordinates of the circle, (x1,y1) and (x2,y2) are the begin and end coordinates of the line segment, r is the radius of the circle
        float cx = center.getX(), cy = center.getY();
        float x1 = begin.getX(), y1 = begin.getY();
        float x2 = end.getX(), y2 = end.getY();
        float r = c.getRadius();

        //Vector from begin to end of the line segment (dx,dy)
        float dx = x2 - x1;
        float dy = y2 - y1;

        // Vector from begin of line segment to center of circle (fx,fy)
        float fx = x1 - cx;
        float fy = y1 - cy;

        // Quadratic coefficients for the intersection formula
        float a = dx * dx + dy * dy;
        float b = 2 * (fx * dx + fy * dy);
        float cVal = (fx * fx + fy * fy) - r * r;

        // Calculate the discriminant to determine intersection for the quadratic equation
        float discriminant = b * b - 4 * a * cVal;

        // If discriminant is negative, no intersection
        if (discriminant < 0) return false;

        // Calculate the two possible intersection points (t1 and t2) along the line segment
        discriminant = (float) Math.sqrt(discriminant);
        float t1 = (-b - discriminant) / (2 * a); // First intersection point
        float t2 = (-b + discriminant) / (2 * a); // Second intersection point

        // Check if either intersection point lies within the line segment (0 <= t <= 1) we use <= and >= to include endpoints
        return (t1 >= 0 && t1 <= 1) || (t2 >= 0 && t2 <= 1);
    }

    @Override
    public boolean intersect(Rectangle r) {
        
        //Get rectangle edges
        float left = r.getLeft(), right = r.getRight();
        float top = r.getTop(), bottom = r.getBottom();

        //Quick check if either endpoint of the line segment is inside the rectangle (not on the edges), if so they intersect
        if ((begin.getX() > left && begin.getX() < right && begin.getY() > bottom && begin.getY() < top) ||
            (end.getX() > left && end.getX() < right && end.getY() > bottom && end.getY() < top)) {
            return true;
        }

        //Define the 4 edges of the rectangle as line segments
        LineSeg topEdge = new LineSeg(new Point(left, top), new Point(right, top));
        LineSeg bottomEdge = new LineSeg(new Point(left, bottom), new Point(right, bottom));
        LineSeg leftEdge = new LineSeg(new Point(left, bottom), new Point(left, top));
        LineSeg rightEdge = new LineSeg(new Point(right, bottom), new Point(right, top));

        //Refer to intersect method for line segments to check if this line segment intersects any of the rectangle edges
        return this.intersect(topEdge) || this.intersect(bottomEdge) ||
               this.intersect(leftEdge) || this.intersect(rightEdge);
     }
}
