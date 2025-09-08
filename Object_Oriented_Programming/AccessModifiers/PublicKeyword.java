package Object_Oriented_Programming.AccessModifiers;

// whenever u use public keyword for class that class will be appear to all 
// for methods and variables also access those on same class, same package-subclass(child class), same package-non subclass, different package-subclass, different package-non subclass
public class PublicKeyword {
  public String Name="ram";

  public void show(){
    System.out.println(Name+" this public keyword example...");
  }
}
