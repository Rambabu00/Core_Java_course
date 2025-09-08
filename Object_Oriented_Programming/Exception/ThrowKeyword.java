package Object_Oriented_Programming.Exception;

public class ThrowKeyword {
     public int i=0;
    public int j = 0;
    public int arr[]= new int[3];
    public String str =null;
    public void show(){
        try{
            j = 15/i;
            if(j==0)  throw new ArithmeticException();
            
            System.out.println(arr[2]);
            System.out.println(str.length());
        }
        catch(ArithmeticException e){
            System.out.println("zero dividing any number is not possible.. "+e);
        }
        catch(IndexOutOfBoundsException e){
            System.out.println("u are trying to access out of the index in array "+e);
        }
        catch(Exception e){
            System.out.println("something went wrong...! "+e);
        }
        finally{   // finally block always excute whether error comes and not
              System.out.println("this is finally block always excute without skipping this part");
        }
    }
}
