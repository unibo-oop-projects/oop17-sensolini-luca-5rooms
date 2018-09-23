package game;

import java.util.LinkedList;

public class Creator implements Runnable{
	
	//private static final int MILLISECONDSPERDRAW = 40;
	private static Creator INSTANCE = null;

	private Thread thread;
	private boolean running = false;
	
	private final LinkedList<GameObject> requests;
	
	private Creator(){
		
	       if (INSTANCE != null){
	           throw new RuntimeException("Use getInstance() method to get the single instance of this class.");
	       } else {
	    	   requests = new LinkedList<GameObject>();
	       }
	    running = true;
		start();
	}
	
	public static Creator getInstance(){
        if(INSTANCE == null){
        	INSTANCE = new Creator();
        }
        return INSTANCE;
    }
	
	@Override
	public void run() {
		while(running){

			requests.forEach(o -> Controller.getInstance().addObject(o));
			requests.clear();
		}
		stop();
	}

	public synchronized void start(){
		thread = new Thread(this);
		thread.start();
		running = true;
	}
	
	public synchronized void stop(){
		try{
			//thread.join();
			running = false;
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	public void addObject(GameObject o){
		requests.add(o);
	}
}
