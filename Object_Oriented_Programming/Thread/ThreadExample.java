package Object_Oriented_Programming.Thread;

// every Thread class extends must should be method name like run()

 class InnerThreadExample extends Thread {
    public  void  run(){
         for (int index = 0; index < 10; index++) {
            System.out.println("Hii..!");
            try {
               Thread.sleep(20); // thread wait for 10 seconds 
          } catch (InterruptedException e) {
               
               e.printStackTrace();
          }
         }
    }
}

 class InnerThreadExample_1 extends Thread {

      public void run(){
           for (int index = 0; index < 10; index++) {
            System.out.println("Hello..!");
               try {
               Thread.sleep(20 );
          } catch (InterruptedException e) {
               
               e.printStackTrace();
          }
         }
    }
}
public class ThreadExample{
    
      public void show(){
      InnerThreadExample innerThreadExample = new InnerThreadExample();
     InnerThreadExample_1 innerThreadExample_1 = new InnerThreadExample_1();
     innerThreadExample.start(); 
     // it will start thread and run run method
     try {
          Thread.sleep(5);
     } catch (InterruptedException e) {
           
          e.printStackTrace();
     }
         innerThreadExample_1.start();
         
          try {
               innerThreadExample_1.join();
                 innerThreadExample.join();
          } catch (InterruptedException e) {
               // 
               e.printStackTrace();
          }
      } 
           
      
      

}
