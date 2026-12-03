public class TestElements {
    public static void main(String[] args) {
        testStaticElements();
        testCollisions();
    }

    static void testStaticElements(){
        
        // Uncomment the following code when you want to test your classes
        Point p1 = new Point(1,1);
		Point p2 = new Point(4,3);
		LineSeg l1 = new LineSeg(new Point(2,2), new Point(5,3));
		LineSeg l2 = new LineSeg(p1, p2);
		Circle c1 = new Circle(p1, 3);
		Circle c2 = new Circle(p2, 5);
		Rectangle r1 = new Rectangle(3,5,3,0);
		Rectangle r2 = new Rectangle(1,7,6,3);
		
		if(Point.getNumOfInstances()!= 4){
			System.out.println("Point.NumberOfInsances error");

		}
		if(LineSeg.getNumOfInstances()!= 2){
			System.out.println("LineSeg.NumberOfInsances error");
		}
		if(Circle.getNumOfInstances()!= 2){
			System.out.println("Circle.NumberOfInsances error");
		}
		if(Rectangle.getNumOfInstances()!= 2){
			System.out.println("Rectangle.NumberOfInsances error");
		}
		if(AbstractElement.getNumOfInstances()!=10){
			System.out.println("AbstractElement.NumberOfInsances error");
		}
    }

    // Write your own test cases for testing intersections
    static void testCollisions(){

			//Test cases for point
	
			// Create geometric elements for testing
			Point pA = new Point(2, 2);
			Point pB = new Point(5, 7);
			LineSeg lA = new LineSeg(new Point(1, 1), new Point(3, 3));
			LineSeg lB = new LineSeg(new Point(4, 4), new Point(7, 8));
			Circle cA = new Circle(new Point(3, 2), 2);
			Circle cB = new Circle(new Point(10, 10), 3);
			Rectangle rA = new Rectangle(0, 4, 5, 1);
			Rectangle rB = new Rectangle(6, 8, 10, 7);
	
			// Test point intersections
			System.out.println("True: Point (2,2)  Point (2,2): " + pA.intersect(new Point(2, 2)));
			System.out.println("True: Point (2,2)  Line (1,1)-(3,3): " + pA.intersect(lA));
			System.out.println("True: Point (2,2)  Circle (3,2,r=2): " + pA.intersect(cA));
			System.out.println("True: Point (2,2)  Rect (0,4,5,1): " + pA.intersect(rA));
			System.out.println("False: Point (2,2)  Point (5,7): " + pA.intersect(pB));
			System.out.println("False: Point (2,2)  Line (4,4)-(7,8): " + pA.intersect(lB));
			System.out.println("False: Point (2,2)  Circle (10,10,r=3): " + pA.intersect(cB));
			System.out.println("False: Point (2,2)  Rect (6,8,10,7): " + pA.intersect(rB));
	
			//Test cases for line segments
	
			// Create geometric elements for testing
			LineSeg l1 = new LineSeg(new Point(0, 0), new Point(3, 3));
			LineSeg l2 = new LineSeg(new Point(2, 1), new Point(4, 4));
			LineSeg l3 = new LineSeg(new Point(5, 5), new Point(7, 7));
			Circle c1 = new Circle(new Point(2, 2), 1);
			Circle c2 = new Circle(new Point(5, 5), 1);
			Rectangle r1 = new Rectangle(0, 3, 5, 0);
			Rectangle r2 = new Rectangle(5, 7, 8, 6);
	
			// Test line segment intersections
			System.out.println("False: Line (0,0)-(3,3)  Line (2,1)-(4,4): " + l1.intersect(l2)); // false (touching corners)
			System.out.println("True: Line (0,0)-(3,3)  Circle (2,2,r=1): " + l1.intersect(c1)); // true
			System.out.println("True: Line (0,0)-(3,3)  Rect (0,3,5,0): " + l1.intersect(r1));  // true
			System.out.println("False: Line (0,0)-(3,3)  Circle (5,5,r=1): " + l1.intersect(c2)); // false
			System.out.println("False: Line (0,0)-(3,3)  Rect (5,7,8,6): " + l1.intersect(r2));  // false
	
			//Test cases for circles
			// Create geometric elements for testing
			Circle circle1 = new Circle(new Point(3, 3), 2);
			Circle circle2 = new Circle(new Point(5, 3), 2);
			Circle circle3 = new Circle(new Point(10, 10), 1);
			Rectangle rect1 = new Rectangle(1, 4, 6, 2);
			Rectangle rect2 = new Rectangle(6, 8, 10, 8);
			// Test circle intersections
			System.out.println("True: Circle (3,3,r=2)  Circle (5,3,r=2): " + circle1.intersect(circle2));
			System.out.println("True: Circle (2,2,r=1)  Rect (1,4,6,2): " + new Circle(new Point(2, 2), 1).intersect(rect1));
			System.out.println("False: Circle (3,3,r=2)  Circle (10,10,r=1): " + circle1.intersect(circle3));
			System.out.println("False: Circle (2,2,r=1)  Rect (6,8,10,8): " + new Circle(new Point(2, 2), 1).intersect(rect2));
			//Test cases for rectangles
			// Create geometric elements for testing
			Rectangle R1 = new Rectangle(1, 4, 4, 2);
			Rectangle R2 = new Rectangle(3, 6, 5, 1);
			Rectangle R3 = new Rectangle(8, 10, 10, 7);
			//	 Test rectangle intersections
			System.out.println("True: Rect (1,4,4,2)  Rect (3,6,5,1): " + R1.intersect(R2));
			System.out.println("False: Rect (1,4,4,2)  Rect (8,10,10,7): " + R1.intersect(R3));

    }
}
