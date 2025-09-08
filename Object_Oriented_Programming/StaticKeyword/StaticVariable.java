package Object_Oriented_Programming.StaticKeyword;

// using static keyword for variables that varables values are same for all the objects created.
// so statice variables can be accessble using object but these variables are same value for all the objects so using class name to access those variable values
// Non-static methods can use static variables 
// static variables are class based members not for object members so those variables are same for all the objects 
public class StaticVariable {
        public static String Name;
    public int cost;
    public String brand;
 static{
    Name="computer";
 }
    public void show() {
        System.out.println("brand: " + brand + " " + "cost: " + cost + " " + "Name: " + Name);
    }

}
