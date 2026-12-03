//Rectangle class that extends AbstractElement and implements CollisionDetector
public class Rectangle extends AbstractElement implements CollisionDetector {

    // variable to keep track of number of Rectangle instances
    private static int numberOfInstances = 0;

    // edges of the rectangle
    private final float left;
    private final float right;
    private final float top;
    private final float bottom;

    // Default rectangle: (0,0) to (1,1)
    public Rectangle() {
        super();
        this.left = 0.0f;
        this.right = 1.0f;
        this.bottom = 0.0f;
        this.top = 1.0f;
        numberOfInstances++;
    }

    // Constructor with custom edges
    public Rectangle(float left, float right, float top, float bottom) {
        super();
        this.left = left;
        this.right = right;
        this.top = top;
        this.bottom = bottom;
        numberOfInstances++;
    }

    // Getters
    public float getLeft() { return left; }
    public float getRight() { return right; }
    public float getTop() { return top; }
    public float getBottom() { return bottom; }

    // Returns how many Rectangle objects were created
    public static int getNumOfInstances() {
        return numberOfInstances;
    }

    /* CollisionDetector methods */

    @Override

    // Check if point is inside or on the rectangle
    public boolean intersect(Point p) { 
        //Get point coordinates
        float x = p.getX();
        float y = p.getY();

        //Check if point is within rectangle bound, we use <= and >= to include edges
        return (x >= left && x <= right && y >= bottom && y <= top);
     }
    @Override
    public boolean intersect(LineSeg l) { 

        //Refer to LineSeg's intersect method for Rectangle to avoid code duplication
        return l.intersect(this);
     }
    public boolean intersect(Rectangle r) { 

        //Quick check if rectangles do not overlap at all, if so they don't intersect
        if (this.right < r.getLeft() || this.left > r.getRight()) return false;
        if (this.top < r.getBottom() || this.bottom > r.getTop()) return false;
        return true;
     }
    public boolean intersect(Circle c) { 

        //Refer to Circle's intersect method for Rectangle to avoid code duplication
        return c.intersect(this);
     }
}
