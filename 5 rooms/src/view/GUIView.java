package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferStrategy;

import javax.swing.*;

import game.Controller;
import minigames.MiniGameFactory;
import minigames.MiniGameFactory.GAMES_ID;

public class GUIView extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final String BGPATH = "img\5 rooms base.png";
	
	private int spacing = 100;
	private final JButton startButton = new MyButton ("Start");
	private final JButton scoreButton = new MyButton ("Score");
	private final JButton quitButton = new MyButton ("Quit");
	
	public GUIView(){
		this.go();
		/*bg = new ImageIcon(this.getClass().getResource("img\5 rooms base.png")).getImage();
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null){
			this.createBufferStrategy(3);
			return;
		}
		
		Graphics g = bs.getDrawGraphics();
		Graphics2D g2d = (Graphics2D) g;
	    g2d.drawImage(bg, 10, 10, null); */
	}
	
	public void go() {
		final JFrame frame = new JFrame();
		frame.setTitle("5 Rooms");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		MiniGameFactory factory = new MiniGameFactory();
		
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int height = (int) screenSize.getHeight();
		int width = (int) screenSize.getWidth();
		
		frame.setSize(height, width/2);
		frame.setLocationRelativeTo(null);
		
		
		GridLayout layout = new GridLayout(0,1);
		layout.setVgap(spacing);
		layout.setHgap(spacing);
		
		final JPanel menuPanel = new JPanel(layout);
		frame.getContentPane().add(menuPanel);
		
		
		menuPanel.add(startButton);
		menuPanel.add(scoreButton);
		menuPanel.add(quitButton);
		
		/*final ActionListener listener = new MyActionListener ();
		
		startButton.addActionListener(new ActionListener(){
				                 				
				                 				public void actionPerformed(ActionEvent e) { 
				                 					factory.StartGame(GAMES_ID.valueOf(SPACE_INVADERS), 10);
				                 				}
		scoreButton.addActionListener(listener);
		quitButton.addActionListener(listener);*/
		
		
		/*startButton.addActionListener(new ActionListener(){
				
				public void actionPerformed(ActionEvent e) { 
					factory.StartGame(GAMES_ID.Cube_Invaders, 10);
				}
		});*/
		
		startButton.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e) { 
				Controller.getInstance().playNext();
			}
		});
		
		scoreButton.addActionListener(new ActionListener(){
			
			public void actionPerformed(ActionEvent e) { 
				
			}
	});
		
		startButton.setBackground(Color.RED);
		scoreButton.setBackground(Color.RED);
		quitButton.setBackground(Color.RED);
		
		startButton.setForeground(Color.WHITE);
		scoreButton.setForeground(Color.WHITE);
		quitButton.setForeground(Color.WHITE);
		
		startButton.setFont(new Font("Arial", Font.BOLD, 16));
		scoreButton.setFont(new Font("Arial", Font.BOLD, 16));
		quitButton.setFont(new Font("Arial", Font.BOLD, 16));
		
		
		JPanel subPanel = new JPanel(new GridBagLayout());
		subPanel.add(menuPanel, new GridBagConstraints());
		frame.getContentPane().add(subPanel, BorderLayout.CENTER);
		subPanel.setOpaque(false);

	    JLabel background = new JLabel();
	    background.setIcon(new ImageIcon(BGPATH));
	    background.setLayout(new FlowLayout());
	    add(background);

		frame.setVisible(true);
		 
	}
	
	private class MyButton extends JButton {
		
		private static final long serialVersionUID = 1L;
		
		public MyButton(String s) {
			super(s);
		}

		public Dimension getPreferredSize(){
			return(new Dimension(160,40));
		}

		public Dimension getMinimumSize(){
			return(new Dimension(160,40));
		}

		public Dimension getMaximumSize(){
			return(new Dimension(160,40));
		}

	}
	
	public void show(){
		this.setVisible(true);
	}
	
	public void hide(){
		//this.setVisible(false);
	}
	
	}
	/*
	private class MyActionListener implements ActionListener {

		@Override
		public void actionPerformed(ActionEvent e) {
			if (e.getSource()==GUIView.this.startButton) {
				//funzione per inizializzare il gioco
			}
			if (e.getSource()==GUIView.this.scoreButton) {
				//funzione per visualizzare i punteggi
			}
			if (e.getSource()==GUIView.this.quitButton) {
				/*public void closeWindow (ActionEvent e1) {
					int a = JOptionPane.showConfirmDialog(rootPane, "Vuoi uscire veramente?", "Quit", JOptionPane.YES_NO_OPTION);
					if (a==JOptionPane.YES_OPTION) {
						System.exit(0);
					}
				}
			
			}
			
		}
		
	*/
	
	
	

