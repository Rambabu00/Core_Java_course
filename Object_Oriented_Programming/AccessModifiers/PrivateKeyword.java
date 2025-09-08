package Object_Oriented_Programming.AccessModifiers;
//for methods and  with private keyword can access on same class only but not same package-subclass(child class), same package-non subclass, different package-subclass, different package-non subclass
// but variables with private keyword can be access on all with the help of getter and setter methods
class CarDemo extends PrivateKeyword{
    public void demo(){
        show();
    }
}

public class PrivateKeyword {
  private String car;
   
  public PrivateKeyword() {
}

  public PrivateKeyword(String car) {
    this.car = car;
  }  
//   private void show(){
//     System.out.println("car Name is "+car);   this method can't be accessble on
//   }
public void show(){
      System.out.println("car Name is "+car);
}
  
}
