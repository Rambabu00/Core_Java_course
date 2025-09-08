package Object_Oriented_Programming.Thread;

class Increment{
    private int count=0;
   public  synchronized void incrementMethod(){
    for (int index = 0; index < 100; index++) {
        count++;
           
    }
   }
   public int getCount() {
    return count;
   }

}

class InnerSynchronized  extends Thread{
    Increment I;
 public InnerSynchronized (Increment I){
    this.I = I;
 }

 public void run(){
     
    I.incrementMethod();
      
 }
    
}

class InnerSynchronized_1 extends Thread {

    Increment I;
    public InnerSynchronized_1 (Increment I){
        this.I = I;
    }

    public  void run(){
          
        I.incrementMethod();
      
    }
}

public class Synchronized {
public void show(){
    Increment increment = new Increment();
   InnerSynchronized innerSynchronized = new InnerSynchronized(increment);
    
  InnerSynchronized_1 innerSynchronized_1 =  new InnerSynchronized_1(increment);
   innerSynchronized.start();
   innerSynchronized_1.start();
    
     try {
        innerSynchronized.join();
        innerSynchronized_1.join();
    } catch (InterruptedException e) {
       
        e.printStackTrace();
    }
     System.out.println(increment.getCount()+" this the total count...!");
}
 
   

      
    

    
}