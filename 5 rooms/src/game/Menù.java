package game;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GraphicsConfiguration;
import java.awt.HeadlessException;
import java.awt.event.ActionListener;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import minigames.CubeInvaders;
import minigames.MiniGame;
import minigames.MiniGameFactory;

public class Menù extends JFrame {

	public Menù(Controller controller) throws HeadlessException {
		// Inizializzazione base
		this.setSize(500, 500);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.getContentPane().setLayout(new BorderLayout());
		

		MiniGameFactory factory = new MiniGameFactory();

		JPanel mainP = new JPanel(new FlowLayout());
		
		final ActionListener valListener = e -> {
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

	public Menù(GraphicsConfiguration arg0) {
		super(arg0);
	}

	public Menù(String arg0) throws HeadlessException {
		super(arg0);
	}

	public Menù(String arg0, GraphicsConfiguration arg1) {
		super(arg0, arg1);
	}

}
