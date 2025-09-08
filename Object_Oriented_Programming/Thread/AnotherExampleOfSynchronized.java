package Object_Oriented_Programming.Thread;

class InnerAnotherExampleOfSynchronized {

    private int count = 0;
    private boolean  shift= true; 
    public synchronized void increment(boolean toggle) {

        while (shift != toggle) {
            try {
                wait();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        count++;
        shift = !shift;
        notify();
    }

    public int getCount() {
        return count;
    }

}

class InnerAnotherExampleOfSynchronized_1 implements Runnable {

    InnerAnotherExampleOfSynchronized innerAnotherExampleOfSynchronized;

    public InnerAnotherExampleOfSynchronized_1(InnerAnotherExampleOfSynchronized innerAnotherExampleOfSynchronized) {
        this.innerAnotherExampleOfSynchronized = innerAnotherExampleOfSynchronized;
    }

    public void run() {
        for (int i = 0; i < 50; i++) {
            innerAnotherExampleOfSynchronized.increment(true);
        }
    }

}

class InnerAnotherExampleOfSynchronized_2 implements Runnable {
    InnerAnotherExampleOfSynchronized innerAnotherExampleOfSynchronized;

    public InnerAnotherExampleOfSynchronized_2(InnerAnotherExampleOfSynchronized innerAnotherExampleOfSynchronized) {
        this.innerAnotherExampleOfSynchronized = innerAnotherExampleOfSynchronized;
    }

    public void run() {
        for (int i = 0; i < 50; i++) {
            innerAnotherExampleOfSynchronized.increment(false); 
        }
    }
}

public class AnotherExampleOfSynchronized {

    public void show(){
       InnerAnotherExampleOfSynchronized innerAnotherExampleOfSynchronized = new InnerAnotherExampleOfSynchronized();

       // here Runnable this reference to the objects 
        Runnable innerAnotherExampleOfSynchronized_1 = new InnerAnotherExampleOfSynchronized_1(innerAnotherExampleOfSynchronized);
        Runnable  innerAnotherExampleOfSynchronized_2 = new InnerAnotherExampleOfSynchronized_2(innerAnotherExampleOfSynchronized);
        Thread thread = new Thread(innerAnotherExampleOfSynchronized_1);
        Thread thread2 = new Thread(innerAnotherExampleOfSynchronized_2);
        thread.start();
        thread2.start();
        
        try {
            thread2.join();
             thread.join();
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
       
        System.out.println("this the count value after increament "+ innerAnotherExampleOfSynchronized.getCount());
    }
}
