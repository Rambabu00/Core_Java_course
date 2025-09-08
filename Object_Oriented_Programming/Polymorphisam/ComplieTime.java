package Object_Oriented_Programming.Polymorphisam;

public class ComplieTime  {
    // methodoverloading is example of complieTime polumorphisam
    
    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public double add(double a, int b) {
        return a + b;
    }
}
