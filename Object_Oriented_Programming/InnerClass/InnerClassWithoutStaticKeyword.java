package Object_Oriented_Programming.InnerClass;

public class InnerClassWithoutStaticKeyword {
     
    public void show(){
        System.out.println("this is outerclass...");
    }
    public class Inner{
      public void show(){
        System.out.println("this is innerclass...");
    }
    }
}
