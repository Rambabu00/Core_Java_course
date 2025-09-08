package Object_Oriented_Programming.Exception;

public class TryWithMultipuleCatch {
    public int i=0;
    public int j = 0;
    public int arr[]= new int[3];
    public String str =null;
    public void show(){
        try{
            j = 15/i; // ArithmeticException
            System.out.println(arr[5]);  // IndexOutOfBoundsException here 
            System.out.println(str.length()); // this exception handle by final catch 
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
    }
}
