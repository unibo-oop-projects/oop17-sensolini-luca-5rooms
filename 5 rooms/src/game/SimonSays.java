package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TimerTask;

import javax.swing.JButton;
import javax.swing.JPanel;

public class SimonSays extends GameObject {
	
	String colors[] = {"green", "red", "yellow", "blue"};
	private List<String> simon = new ArrayList<>();
	private List<String> player = new ArrayList<>();
	private JButton green;
	private JButton red;
	private JButton yellow;
	private JButton blue;
	private boolean ok = true;

	public SimonSays(int x, int y, ID id) {
		super(x, y, id);
	}

	@Override
	public void tick() {}

	@Override
	public void render(Graphics g) {
		JPanel panel = new JPanel();
		GridLayout layout = new GridLayout(2, 2);
		panel.setLayout(layout);
		this.green = new JButton();
		green.setBackground(Color.green);
		green.setActionCommand("green");
		panel.add(green);
		this.red = new JButton();
		red.setBackground(Color.red);
		red.setActionCommand("red");
		panel.add(red);
		this.yellow = new JButton();
		yellow.setBackground(Color.yellow);
		yellow.setActionCommand("yellow");
		panel.add(yellow);
		this.blue = new JButton();
		blue.setBackground(Color.blue);
		blue.setActionCommand("blue");
		panel.add(blue);
	}

	@Override
	public void keyPressed(int k) {
		String e = Integer.toString(k);
		player.add(e);
	}

	@Override
	public void keyReleased(int k) {}
	
	private void simonKeyPressed() {
		String simonSequence = colors[new Random().nextInt(colors.length)];
		simon.add(simonSequence);
	}
	
	private void changeColor() {
		int time = 1000;
		for(String col : simon) {
			new java.util.Timer().schedule(new TimerTask() {
				
				@Override
				public void run() {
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
					}
				}
			}, time);
			time = time + 500;
			
			new java.util.Timer().schedule(new TimerTask() {
				
				@Override
				public void run() {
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
			}, time);
			time = time + 250;			
		}
	}
	
	private void compareSequences() {
		for(int i=0; i < player.size(); i++) {
			if(player.get(i).equals(simon.get(i))) {
				ok = true;
			} else {
				ok = false;
				System.exit(0);
			}
		}
	}
}
