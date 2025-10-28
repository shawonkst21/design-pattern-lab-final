interface Prototype { 
    Prototype clone(); 
} 
 
// Step 2: Concrete class that implements clone 
class button implements Prototype { 
    private String type; 
    private String operation ; 
 
    public button(String type, String operation) { 
        this.type = type; 
        this.operation = operation; 
    } 
 
    public void perfromeOpeation(String operation) { 
        this.operation = operation; 
    } 
 
    @Override 
    public Prototype clone() { 
        // create a new object with same data 
        return new button(this.type, this.operation); 
    } 
 
    public void showOperation () { 
        System.out.println("Shape: " + type + ", Color: " + operation); 
    } 
} 
 
// Step 3: Use the prototype 
public class prototype { 
    public static void main(String[] args) { 
        button add = new button("Circle", "Red"); // original object 
        button anotherCircle = (button) add.clone(); // clone the object 
 
        anotherCircle.perfromeOpeation("sum"); // modify cloned one 
 
        add.showOperation();         // Shape: Circle, Color: Red 
        anotherCircle.showOperation();  // Shape: Circle, Color: Blue 
    } 
} 