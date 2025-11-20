import java.awt.EventQueue;
import javax.swing.JFrame;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class Calculadora {
	private JFrame frame;
	private JTextField C1;
	private JTextField C2;
	public static void main(String[] args) {
					Calculadora window = new Calculadora();
					window.frame.setVisible(true);
	}
	public Calculadora() {
		initialize();
	}
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setFont(new Font("Palatino", Font.BOLD | Font.ITALIC, 16));
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Número 1: ");
		lblNewLabel.setBounds(44, 37, 71, 21);
		frame.getContentPane().add(lblNewLabel);
		
		C1 = new JTextField();
		C1.setBounds(178, 34, 130, 26);
		frame.getContentPane().add(C1);
		C1.setColumns(10);
		
		JLabel lblNmero = new JLabel("Número 2: ");
		lblNmero.setBounds(44, 82, 71, 21);
		frame.getContentPane().add(lblNmero);
		
		C2 = new JTextField();
		C2.setColumns(10);
		C2.setBounds(178, 79, 130, 26);
		frame.getContentPane().add(C2);
		
		JLabel suma = new JLabel("Suma");
		suma.setBounds(44, 144, 61, 16);
		frame.getContentPane().add(suma);
		
		JLabel resta = new JLabel("Resta");
		resta.setBounds(44, 162, 61, 16);
		frame.getContentPane().add(resta);
		
		JLabel multiplicacion = new JLabel("Multiplicación");
		multiplicacion.setBounds(44, 180, 94, 16);
		frame.getContentPane().add(multiplicacion);
		
		JLabel division = new JLabel("División");
		division.setBounds(44, 197, 220, 16);
		frame.getContentPane().add(division);
		
		JLabel potencia = new JLabel("Potencia");
		potencia.setBounds(44, 216, 61, 16);
		frame.getContentPane().add(potencia);
		
		JButton btnNewButton = new JButton("Calcular");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			String a1 = C1.getText();
			String b1 = C2.getText();
			
			double a = Double.parseDouble(a1);
			double b = Double.parseDouble(b1);
			
			String div = ("No se puede dividir entre cero");
			
			double s1 = a+b;
			double r1 = a-b;
			double m1 = a*b;
			double p1 = Math.pow(a, b);
			
			if(b==0) {
				division.setText(div);
			}else {
				double d1 = a/b;
				String d = Double.toString(d1); 
				division.setText(d);
			}
			String s = Double.toString(s1); 
			suma.setText(s);
			
			String r = Double.toString(r1); 
			resta.setText(r);
			
			String m = Double.toString(m1); 
			multiplicacion.setText(m);
			
			String p = Double.toString(p1); 
			potencia.setText(p);
			}
		});
		btnNewButton.setBounds(178, 129, 117, 29);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				C1.setText("");
				C2.setText("");
			}
		});
		btnBorrar.setBounds(289, 129, 117, 29);
		frame.getContentPane().add(btnBorrar);
		
		
	}
}
