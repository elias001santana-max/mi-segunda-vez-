
import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class IMC {
	private JFrame frame;
	private JTextField C1;
	private JTextField C2;
	public static void main(String[] args) {
					IMC window = new IMC();
					window.frame.setVisible(true);
	}

	public IMC() {
		initialize();
	}
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Peso en kg");
		lblNewLabel.setBounds(25, 51, 96, 16);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Altura en m");
		lblNewLabel_1.setBounds(25, 92, 96, 16);
		frame.getContentPane().add(lblNewLabel_1);
		
		C1 = new JTextField();
		C1.setBounds(133, 46, 130, 26);
		frame.getContentPane().add(C1);
		C1.setColumns(10);
		
		C2 = new JTextField();
		C2.setColumns(10);
		C2.setBounds(133, 87, 130, 26);
		frame.getContentPane().add(C2);
		
		JLabel xIMC = new JLabel("IMC:");
		xIMC.setBounds(25, 168, 61, 16);
		frame.getContentPane().add(xIMC);
		
		JButton btnNewButton = new JButton("Agregar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String a = C1.getText();
			String b = C2.getText();
			
			double p = Double.parseDouble(a);
			double h1 = Double.parseDouble(b);
			double h2 = Math.pow(h1, 2);	
			double imc1 = p/h2;
			String IMC = Double.toString(imc1);
			
			xIMC.setText(IMC);
			
			}
		});
		btnNewButton.setBounds(289, 46, 117, 29);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			C1.setText("");
			C2.setText("");
			}
		});
		btnBorrar.setBounds(289, 87, 117, 29);
		frame.getContentPane().add(btnBorrar);
		
		
	}
}
