import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.event.ChangeListener;
import javax.swing.event.ChangeEvent;


public class Tablas {
	
	private JFrame frame;
	private JSlider slider1;
	private JLabel Num1;
	public static void main(String[] args) {
					Tablas window = new Tablas();
					window.frame.setVisible(true);
									
	}
	public Tablas() {
		initialize();
		
	}
	
	private void initialize() {
		
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Número");
		lblNewLabel.setBounds(34, 38, 61, 16);
		frame.getContentPane().add(lblNewLabel);
		
		JLabel Num1 = new JLabel("0");
		Num1.setBounds(309, 38, 61, 16);
		frame.getContentPane().add(Num1);
		
		JLabel x1 = new JLabel("Multiplicado por 1");
		x1.setBounds(34, 100, 140, 16);
		frame.getContentPane().add(x1);
		
		JLabel x2 = new JLabel("Multiplicado por 2");
		x2.setBounds(34, 119, 140, 16);
		frame.getContentPane().add(x2);
		
		JLabel x3 = new JLabel("Multiplicado por 3");
		x3.setBounds(34, 138, 140, 16);
		frame.getContentPane().add(x3);
		
		JLabel x4 = new JLabel("Multiplicado por 4");
		x4.setBounds(34, 155, 140, 16);
		frame.getContentPane().add(x4);
		
		JLabel x5 = new JLabel("Multiplicado por 5");
		x5.setBounds(34, 173, 140, 16);
		frame.getContentPane().add(x5);
		
		JLabel x6 = new JLabel("Multiplicado por 6");
		x6.setBounds(238, 100, 132, 16);
		frame.getContentPane().add(x6);
		
		JLabel x7 = new JLabel("Multiplicado por 7");
		x7.setBounds(238, 119, 132, 16);
		frame.getContentPane().add(x7);
		
		JLabel x8 = new JLabel("Multiplicado por 8");
		x8.setBounds(238, 138, 132, 16);
		frame.getContentPane().add(x8);
		
		JLabel x9 = new JLabel("Multiplicado por 9");
		x9.setBounds(238, 155, 132, 16);
		frame.getContentPane().add(x9);
		
		JLabel x10 = new JLabel("Multiplicado por 10");
		x10.setBounds(238, 173, 132, 16);
		frame.getContentPane().add(x10);

		
		JSlider slider1 = new JSlider();
		slider1.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				Num1.setText(""+slider1.getValue());
				int t = slider1.getValue();
				
				int a1 = t*1;
				int b1 = t*2;
				int c1 = t*3;
				int d1 = t*4;
				int f1 = t*5;
				int g1 = t*6;
				int h1 = t*7;
				int i1 = t*8;
				int j1 = t*9;
				int k1 = t*10;
				
				String X1 = Double.toString(a1); 
				x1.setText(t+"*1 = "+X1);
				
				String X2 = Double.toString(b1); 
				x2.setText(t+"*2 = "+X2);
				
				String X3 = Double.toString(c1); 
				x3.setText(t+"*3 = "+X3);
				
				String X4 = Double.toString(d1); 
				x4.setText(t+"*4 = "+X4);
				
				String X5 = Double.toString(f1); 
				x5.setText(t+"*5 = "+X5);
				
				String X6 = Double.toString(g1); 
				x6.setText(t+"*6 = "+X6);
				
				String X7 = Double.toString(h1); 
				x7.setText(t+"*7 = "+X7);
				
				String X8 = Double.toString(i1); 
				x8.setText(t+"*8 = "+X8);
				
				String X9 = Double.toString(j1); 
				x9.setText(t+"*9 = "+X9);
				
				String X10 = Double.toString(k1); 
				x10.setText(t+"*10 = "+X10);
			}
		});
		slider1.setBounds(107, 38, 190, 16);
		frame.getContentPane().add(slider1);		
	}
}
