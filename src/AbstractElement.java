
// Abstract class representing a generic element
public abstract class AbstractElement {
    
    // Static counter for all instances of AbstractElement and its subclasses
    private static int numberofInstances = 0;
    
    // Increment the counter whenever a new instance is created (constructor call)
    protected AbstractElement() {
        numberofInstances++;
    }

    // Get the total number of instances created
    public static int getNumOfInstances() {
        return numberofInstances;
    }
}
