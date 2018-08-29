package game;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GraphicsConfiguration;
import java.awt.HeadlessException;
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
         /*   JButton jb = (JButton) e.getSource();
            jb.setEnabled(false);
            try {
                Model.Result res = model.numberDrawn(Integer.parseInt(jb.getText()));
                if (res == Model.Result.TOMBOLINA) {
                    JOptionPane.showMessageDialog(this, "TOMBOLINA");
                    System.exit(0);
                }
                if (res == Model.Result.AMBO) {
                    JOptionPane.showMessageDialog(this, "AMBO");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "ERRORE: " + ex.getMessage());
            }*/
        };
		//factory.allOrdered().forEach(g -> g.getName());//.forEach(n -> mainP.add(new JButton(n)));
		//        List<JButton> buttonValues = model.getValues().stream().map(String::valueOf).map(JButton::new).collect(Collectors.toList());
		List<JButton> buttonValues = factory.allOrdered().stream().map(g -> g.getName()).map(JButton::new).collect(Collectors.toList());
        buttonValues.forEach(b -> {
            b.addActionListener(valListener);
            mainP.add(b);
        });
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
