package game;

import javax.swing.JFrame;

import minigames.MiniGame;

public class Game extends JFrame implements Runnable {
    private static final long serialVersionUID = -7296007348688025657L;
    //private static final int WIDTH = 640, HEIGHT = WIDTH / 12 * 9;

	private Thread thread;
	private boolean running = false;
	private Controller handler;
	private Menu menu;

	public Game (){
		menu = new Menu(handler);
		handler = new Controller(); //handles graphics and ticks
		//new Window(WIDTH, HEIGHT, "5 Rooms", this);
		//this.add(handler.getView());
		
		//handler.addObject(new Player(WIDTH/2-32, HEIGHT/2-32, ID.Player));
		//handler.addObject(new AngryBall(0, 0, ID.Enemy, handler));	
	}

	public synchronized void start(){
		thread = new Thread(this);
		thread.start();
		running = true;
	}

	public synchronized void stop(){
		try{
			thread.join();
			running = false;
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	public void run(){

		
		while(running){
			
		}
		stop();
	}
	

	
	public int startGame(MiniGame game){
		return 1;
	}


	public static void main(String args []){
		new Game();
	}
}
