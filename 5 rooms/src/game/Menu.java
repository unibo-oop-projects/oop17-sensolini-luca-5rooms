package game;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GraphicsConfiguration;
import java.awt.HeadlessException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import game.Minigames.GAMES_ID;
import minigames.MiniGameFactory;

public class Menu extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8786484593861788991L;

	public Menu(Controller controller) throws HeadlessException {
		// Inizializzazione base
		this.setSize(500, 500);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.getContentPane().setLayout(new BorderLayout());
		
		MiniGameFactory factory = new MiniGameFactory();

		JPanel mainP = new JPanel(new FlowLayout());
		
		final ActionListener valListener = e -> {
			Minigames.StartGame(GAMES_ID.Cube_Invaders);
        };
		List<JButton> buttonValues = factory.allNames().
				                             stream().
				                             map(s -> new JButton(s)).
				                             peek(b -> b.addActionListener(new ActionListener(){
				                 				
				                 				public void actionPerformed(ActionEvent e) { 
				                 					Minigames.StartGame(GAMES_ID.valueOf(b.getText())); 
				                 				}
				                 				
				                 			})).
				                             peek(b -> mainP.add(b)).
				                             collect(Collectors.toList());
		
		//Non posso fare questa operazione con Peek e streams, causa stack overflow
		
 
		this.getContentPane().add(BorderLayout.CENTER,mainP);

		this.setVisible(true);
	}

	public Menu(GraphicsConfiguration arg0) {
		super(arg0);
	}

	public Menu(String arg0) throws HeadlessException {
		super(arg0);
	}

	public Menu(String arg0, GraphicsConfiguration arg1) {
		super(arg0, arg1);
	}

}
