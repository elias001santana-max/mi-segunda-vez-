import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
public class fgeneral1 {
	private JFrame frame;
	private JTextField C1;
	private JTextField C2;
	private JTextField C3;
	public static void main(String[] args) {
					fgeneral1 window = new fgeneral1();
					window.frame.setVisible(true);
	}
	public fgeneral1() {
		initialize();
	}
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Ingresa el valor de a: ");
		lblNewLabel.setBounds(10, 55, 140, 14);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Ingresa el valor de b: ");
		lblNewLabel_1.setBounds(10, 80, 140, 14);
		frame.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Ingresa el valor de c: ");
		lblNewLabel_2.setBounds(10, 105, 140, 14);
		frame.getContentPane().add(lblNewLabel_2);
		
		C1 = new JTextField();
		C1.setBounds(209, 52, 86, 20);
		frame.getContentPane().add(C1);
		C1.setColumns(10);
		
		C2 = new JTextField();
		C2.setBounds(209, 77, 86, 20);
		frame.getContentPane().add(C2);
		C2.setColumns(10);
		
		C3 = new JTextField();
		C3.setBounds(209, 102, 86, 20);
		frame.getContentPane().add(C3);
		C3.setColumns(10);
		
		JLabel Ffinal = new JLabel("X1 es igual a:");
		Ffinal.setBounds(10, 163, 140, 14);
		frame.getContentPane().add(Ffinal);
		
		JLabel Ffinal1 = new JLabel("X2 es igual a:");
		Ffinal1.setBounds(10, 188, 140, 14);
		frame.getContentPane().add(Ffinal1);
		
		JLabel xd = new JLabel("En caso de 2 soluciones:");
		xd.setBounds(10, 130, 117, 14);
		frame.getContentPane().add(xd);
		
		JLabel xd1 = new JLabel("En caso de 1 solución:");
		xd1.setBounds(161, 130, 117, 14);
		frame.getContentPane().add(xd1);
		
		JLabel Ffinal2 = new JLabel("X es igual a:");
		Ffinal2.setBounds(161, 163, 140, 14);
		frame.getContentPane().add(Ffinal2);
		
		JButton btnNewButton = new JButton("Calcular");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String a1 = C1.getText();
				String b1 = C1.getText();
				String c1 = C1.getText();
				
				double a = Double.parseDouble(a1);
				double b = Double.parseDouble(a1);
				double c = Double.parseDouble(a1);
				
				double i = Math.pow(b, 2);
				double j = 4*a*c;
				double y = i-j;
				
				if(y>0) {
					double x1=(-b+(Math.sqrt(y))/(a*2));
					double x2=(-b-(Math.sqrt(y))/(a*2));
					
					String X1 = Double.toString(x1);
					Ffinal.setText("X= "+X1);
					String X2 = Double.toString(x2);
					Ffinal.setText("X= "+X2);
					
				}else if(y==0) {
					double x3=-b/(a*2);
					String x4 = Double.toString(x3);
					Ffinal2.setText("X= "+x4);
					Ffinal.setText("");
					Ffinal1.setText("");
					xd.setText("");
					xd1.setText("");
				}else {
					Ffinal.setText("");
					Ffinal1.setText("");
					xd.setText("");
					xd1.setText("");
					Ffinal2.setText("No hay solución");
				}
			}
		});
		btnNewButton.setBounds(320, 51, 89, 23);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Borrar");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			C1.setText("");
			C2.setText("");
			}
		});
		btnNewButton_1.setBounds(320, 76, 89, 23);
		frame.getContentPane().add(btnNewButton_1);
		
		
	}
}
