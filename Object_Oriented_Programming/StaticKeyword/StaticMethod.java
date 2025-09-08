package Object_Oriented_Programming.StaticKeyword;

// static variables can be used in static methods but not instant variables due to instant variables can be different for different objects so when u call static method it wil be confuse which object properties
// static methods can be called using class names instead of creating obj of that class 
public class StaticMethod {

    public static void show(StaticVariable obj) {
        StaticVariable.Name = "DESKTOP";
        System.out.println("brand: " + obj.brand + " " + "cost: " + obj.cost + " " + "Name: " + StaticVariable.Name);
    }
}
