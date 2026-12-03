
//Point class that represents a point in 2D space and implements collision detection with other geometric shapes.
public class Point extends AbstractElement implements CollisionDetector {
    
    // variable to keep track of number of Point instances
    private static int numberofInstances = 0;

    // coordinates of the point (x,y)
    private final float x;
    private final float y;

    // Original point at (0,0), constructor. Super calls AbstractElement constructor to increment instance counter
    public Point() {
        super();
        this.x = 0;
        this.y = 0;
        numberofInstances++;
    }

    // Constructor with any coordinates. Super calls AbstractElement constructor to increment instance counter
    public Point(float x, float y) {
        super();
        this.x = x;
        this.y = y;
        numberofInstances++;
    }

    //Get methods for x and y coordinates and number of Point instances
    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public static int getNumOfInstances() {
        return numberofInstances;
    }

    /*------------_Collision Detector Code-------------- */

    //Overriding intersect methods for Point, LineSeg, Circle, and Rectangle
    @Override

    //Check if this point has same coordinates as another point, calls getX() and getY() methods of the other point
    public boolean intersect(Point p) { 
        
        return (this.x == p.getX() && this.y == p.getY());
    }

    @Override
    public boolean intersect(LineSeg l) { 
    
        //2 points (a and b) that define the line segment (begin and end)
        Point a = l.getBegin();
        Point b = l.getEnd();

        //Cross product to check if point is on the line defined by points a and b
        float cross = (this.y - a.getY()) * (b.getX() - a.getX()) - 
        (this.x - a.getX()) * (b.getY() - a.getY());

        // If cross product is not close to zero, point is not on the line. The 1e-6 is a small tolerance for float errosrs
        if (Math.abs(cross) > 1e-6) return false;

        // Check if the point is within the bounds of the line segment. Using min and max to handle line segments in any direction
        float minX = Math.min(a.getX(), b.getX());
        float maxX = Math.max(a.getX(), b.getX());
        float minY = Math.min(a.getY(), b.getY());
        float maxY = Math.max(a.getY(), b.getY());

        // Return true if point is within the bounds of the line segment, with a small tolerance for float errors
        return (this.x >= minX - 1e-6 && this.x <= maxX + 1e-6 &&
                this.y >= minY - 1e-6 && this.y <= maxY + 1e-6);
    }

    @Override
    public boolean intersect(Circle c) { 

        //Center point of the circle
        Point center = c.getCenter();

        //Dx and dy are the differences in x and y coordinates between this point and the circle's center
        float dx = this.x - center.getX();
        float dy = this.y - center.getY();

        //Calculation of distance using Pythagorean theorem (distance squared to avoid sqrt for efficiency)
        float distanceSquared = dx * dx + dy * dy;

        //Calculate radius squared
        float radiusSquared = c.getRadius() * c.getRadius();

        // Return true if the distance squared is less than or equal to radius squared (point is inside or on the circle)
        return distanceSquared <= radiusSquared;
     }

    public boolean intersect(Rectangle r) { 

        // Get the edges of the rectangle using its getter methods
        float left = r.getLeft();
        float right = r.getRight();
        float top = r.getTop();
        float bottom = r.getBottom();

        // Check if the point is strictly inside the rectangle (not on the edges), thats why we use > and < instead of >= and <=
        return (this.x > left && this.x < right && 
        this.y > bottom && this.y < top);

     }


}
