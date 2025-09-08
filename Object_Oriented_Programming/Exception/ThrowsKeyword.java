package Object_Oriented_Programming.Exception;
class A{
    public int divid(int i, int j) throws ArithmeticException{

   int result = j/i;
    return result;
    }
}
public class ThrowsKeyword {
    public int i=0;
    public int j = 20;

    public void show(){
  A a = new A();
  try {
    int res = a.divid(i, j);
    System.out.println(res);
  } catch (ArithmeticException e) {
    System.out.println("zero dividing any number is not possible.. "+e);
  }
   catch(Exception e){
            System.out.println("something went wrong...! "+e);
        }
    }
}
