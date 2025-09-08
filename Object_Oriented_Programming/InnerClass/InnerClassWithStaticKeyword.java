package Object_Oriented_Programming.InnerClass;

public class InnerClassWithStaticKeyword {
      
    public void show(){
        System.out.println("this is outerclass...");
    }
   public static class Inner{
      public void show(){
        System.out.println("this is innerclass...");
    }
    }
}
