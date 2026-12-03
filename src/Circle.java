//Circle class implementing CollisionDetector interface extending AbstractElement
public class Circle extends AbstractElement implements CollisionDetector {

    // variable to keep track of number of Circle instances
    private static int numberOfInstances = 0;

    // center point and radius of the circle
    private final Point center;
    private final float radius;

    // Default circle: center at (0,0), radius = 1
    public Circle() {
        super();
        this.center = new Point(0.0f, 0.0f);
        this.radius = 1.0f;
        numberOfInstances++;
    }

    // Constructor with custom center and radius
    public Circle(Point center, float radius) {
        super();
        this.center = center;
        this.radius = radius;
        numberOfInstances++;
    }

    // Getters
    public Point getCenter() {
        return center;
    }

    public float getRadius() {
        return radius;
    }

    // Circle-specific counter
    public static int getNumOfInstances() {
        return numberOfInstances;
    }

    /* CollisionDetector methods */

    @Override

    // Check if point is inside or on the circle using distance formula
    public boolean intersect(Point p) { 
        //Dx and Dy are the differences in x and y coordinates between point p and the circle's center
        float dx = p.getX() - center.getX();
        float dy = p.getY() - center.getY();
        //Calculate the squared distance from point p to the circle's center using the Pythagorean theorem (squared to avoid computing a square root)
        float distanceSquared = dx * dx + dy * dy;
        //Compare the squared distance to the squared radius to determine if point p is inside or on the circle
        return distanceSquared <= radius * radius;
     }
    @Override 
    public boolean intersect(LineSeg l) { 
        //Refer to LineSeg's intersect method for Circle to avoid code duplication
        return l.intersect(this);
     }

    @Override
    public boolean intersect(Rectangle r) { 

        //Get rectangle edges
        float left = r.getLeft();
        float right = r.getRight();
        float top = r.getTop();
        float bottom = r.getBottom();

        //Quick check if the center of the circle is inside the rectangle (not on the edges), if so they intersect. helperclamp method helps to find the closest point on the rectangle to the circle's center
        float closestX = helperClamp(center.getX(), left, right);
        float closestY = helperClamp(center.getY(), bottom, top);

        //Calculate the distance from the circle's center to this closest point
        float dx = center.getX() - closestX;
        float dy = center.getY() - closestY;

        //Calculate the squared distance and compare to radius squared to determine intersection
        float distanceSquared = dx * dx + dy * dy;

        // If the distance squared is less than or equal to radius squared, they intersect
        return distanceSquared <= radius * radius;
     }

    @Override
    public boolean intersect(Circle c) { 

        //dx and dy are the differences in x and y coordinates between the centers of the two circles
        float dx = c.getCenter().getX() - this.center.getX();
        float dy = c.getCenter().getY() - this.center.getY();

        // Calculate the squared distance between the two circle centers using the Pythagorean theorem (squared to avoid computing a square root)
        float distanceSquared = dx * dx + dy * dy;

        // Calculate the sum of the radii of both circles
        float radiusSum = this.radius + c.getRadius();

        // Return true if the squared distance between centers is less than or equal to the squared sum of the radii (indicating intersection or touching)
        return distanceSquared <= radiusSum * radiusSum;
     }


     // Helper method to clamp a value between a minimum and maximum
     private float helperClamp(float value, float min, float max) {
        // If value is less than min, return min; if greater than max, return max; otherwise return value
        if (value < min) return min;
        if (value > max) return max;
        return value;
     }
}
