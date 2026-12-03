
//interface for collision detection
public interface CollisionDetector {

    //Method to check for intersection with point, line segment, circle, and rectangle
    boolean intersect(Point p);

    boolean intersect(LineSeg l);

    boolean intersect (Circle c);

    boolean intersect (Rectangle r);
    
}
