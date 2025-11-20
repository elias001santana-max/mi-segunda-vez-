import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
public class hola {
	private JFrame frame;
	private JTextField C1;
	public static void main(String[] args) {
					hola window = new hola();
					window.frame.setVisible(true);
	}
	public hola() {
		initialize();
	}
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel Hola = new JLabel("Hola");
		Hola.setFont(new Font("Palatino", Font.BOLD | Font.ITALIC, 36));
		Hola.setBounds(28, 124, 393, 55);
		frame.getContentPane().add(Hola);
		
		JLabel lblNewLabel_1 = new JLabel("Ingresa tu nombre: ");
		lblNewLabel_1.setFont(new Font("Palatino Linotype", Font.BOLD | Font.ITALIC, 17));
		lblNewLabel_1.setBounds(28, 32, 144, 23);
		frame.getContentPane().add(lblNewLabel_1);
		
		C1 = new JTextField();
		C1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String n = C1.getText();
			Hola.setText("Hola: "+n);
			}
		});
		C1.setBounds(179, 27, 235, 26);
		frame.getContentPane().add(C1);
		C1.setColumns(10);
	}

}
