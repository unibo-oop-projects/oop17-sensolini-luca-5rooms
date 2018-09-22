package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.TimerTask;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import minigames.MiniGameFactory.GAMES_ID;

public class SimonSays extends GameObject {
	
	private static final String colors[] = {"green", "red", "yellow", "blue"};
	
	private final LinkedList<String> simon;
	private final Iterator<String> expected;
	
	private String player;
	private JButton green;
	private JButton red;
	private JButton yellow;
	private JButton blue;
	private boolean ok = true;
	private boolean next = true;
	private boolean wait = false;
	private int difficulty;

	public SimonSays(int x, int y, ID id, int difficulty) {
		super(x, y, id);
		difficulty = difficulty;
		simon = new LinkedList<String>();
		expected = simon.listIterator();
		player = new String();
		
		
		JFrame frame = new JFrame();
		JPanel panel = new JPanel();
		GridLayout layout = new GridLayout(2, 2);
		panel.setLayout(layout);
		
		this.green = new JButton();
		green.setBackground(Color.green);
		green.setActionCommand("green");
		green.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e) { 
				player = "green";
				compareSequences();
			}
	});
		panel.add(green);
		
		this.red = new JButton();
		red.setBackground(Color.red);
		red.setActionCommand("red");
		red.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e) { 
				player = "red";
				compareSequences();
			}
	});
		panel.add(red);
		
		this.yellow = new JButton();
		yellow.setBackground(Color.yellow);
		yellow.setActionCommand("yellow");
		yellow.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e) { 
				player = "yellow";
				compareSequences();
			}
	});
		panel.add(yellow);
		
		this.blue = new JButton();
		blue.setBackground(Color.blue);
		blue.setActionCommand("blue");
		blue.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e) { 
				player = "blue";
				compareSequences();
			}
	});
		panel.add(blue);

		frame.getContentPane().add(panel);
		frame.setSize(640, 640/12*9);
		frame.setLocationRelativeTo(null);
		panel.setVisible(true);
		frame.setVisible(true);
	}

	@Override
	public void tick() {
		if (next) { //begin new sequence
			simon.clear();
			
			String simonSequence;
			for (int i = (3 + difficulty); i > 0 ; i--) {
				simonSequence = colors[new Random().nextInt(colors.length)];
				simon.add(simonSequence);
			}
		}
		if (!wait) {
			/*try {
				this.wait(2000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}*/
			changeColor();
			wait = true;
		}
		
	}

	@Override
	public void render(Graphics g) {

	}

	@Override
	public void keyPressed(int k) {
	}

	@Override
	public void keyReleased(int k) {}
	
	private void simonKeyPressed() {
		String simonSequence = colors[new Random().nextInt(colors.length)];
		simon.add(simonSequence);
	}
	
	private void changeColor() {
		for(String col : simon) {

					switch(col) 
					{
						case "green":
							green.setBackground(Color.white);
							break;
						case "red":
							red.setBackground(Color.white);
							break;
						case "yellow":
							yellow.setBackground(Color.white);
							break;
						case "blue":
							blue.setBackground(Color.white);
							break;
						default:
							break;
					
				};
				/*try {
				this.wait(1000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}*/
			

					switch(col) {
						case "green":
							green.setBackground(Color.green);
							break;
						case "red":
							red.setBackground(Color.red);
							break;
						case "yellow":
							yellow.setBackground(Color.yellow);
							break;
						case "blue":
							blue.setBackground(Color.blue);
							break;
						default:
							break;
					
				}

		
		}
	}
	
	private void compareSequences() {
		if (player.compareTo(expected.next()) != 0) {
			Controller.getInstance().FailState();
		} else if(!expected.hasNext()) {
			Controller.getInstance().SuccessState();
		}
	}

	@Override
	public void mouseDragged(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseMoved(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public Rectangle getBounds() {
		// TODO Auto-generated method stub
		return null;
	}
}
