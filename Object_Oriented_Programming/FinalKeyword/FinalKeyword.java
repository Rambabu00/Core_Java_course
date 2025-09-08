package Object_Oriented_Programming.FinalKeyword;


// class inher extends FinalKeyword{
    // when u are using final keyword to  class that class can't be inheritance means can't be create subclass 
// }


// class inher extends FinalKeyword{
//     public void show(){
     // if FinalKeyword class is not final class we can create subclass but if any method is final method in subclass we can't override that parent method
//     }
// }
// final keyword for variables we can't change the value of it 
public  class FinalKeyword {
    public final String Name="GOWRI"; 
    public final void show(){
      System.out.println(Name+"   this is final keyword class");
    }
}
