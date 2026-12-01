import java.lang.*;

public class ThreadAction {
	
	/*
	 *lamda : define what action to perform when used an interface method ->
	 */
	
	public static void main (String[]args) {
		
		//1. start() execute task
		Thread t1 = new Thread (()-> System.out.println("hello"));
		t1.start();
		
		//2. sleep() pause task for a set of time.. have exception so put try
		Thread t2 = new Thread (() -> {
			System.out.println("test sleep 3 second"); 
			try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("done sleep 3 second"); 
			});
		t2.start();
		
		//3. wait() pause for wait other condition/notification
		Object lock = new Object();
		
		Thread worker = new Thread (() -> {
			synchronized (lock) {
				try {
					System.out.println("worker is working");
					
					lock.wait(); //release lock for get salary
					
					System.out.println("get salary");
				}
				catch (InterruptedException e){
					e.printStackTrace();
				}
			}	
		});
		worker.start();
		
		Thread boss = new Thread(() ->{
			synchronized(lock) {
			System.out.println("Transfer salary");
			try {
				Thread.sleep(5000);// wait 5 sec before transfer	
			}
			catch (InterruptedException e) {
				e.printStackTrace();
			}
			System.out.println("Done transfer");
			lock.notify(); //give response for wait() method
			}
		});
		boss.start();
		
	}

}
