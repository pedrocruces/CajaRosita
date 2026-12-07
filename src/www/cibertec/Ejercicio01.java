package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class Ejercicio01 {

	private JFrame MochilabyPedroCruces;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.MochilabyPedroCruces.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		MochilabyPedroCruces = new JFrame();
		MochilabyPedroCruces.setTitle("Mochila by Pedro Cruces");
		MochilabyPedroCruces.setBounds(100, 100, 450, 300);
		MochilabyPedroCruces.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		MochilabyPedroCruces.getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Modelo");
		lblNewLabel.setBounds(10, 11, 46, 14);
		MochilabyPedroCruces.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(10, 36, 46, 14);
		MochilabyPedroCruces.getContentPane().add(lblNewLabel_1);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(66, 7, 98, 22);
		MochilabyPedroCruces.getContentPane().add(comboBox);
		
		textField = new JTextField();
		textField.setBounds(66, 33, 98, 20);
		MochilabyPedroCruces.getContentPane().add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Procesar");
		btnNewButton.setBounds(335, 7, 89, 23);
		MochilabyPedroCruces.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Limpiar");
		btnNewButton_1.setBounds(335, 32, 89, 23);
		MochilabyPedroCruces.getContentPane().add(btnNewButton_1);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 75, 414, 175);
		MochilabyPedroCruces.getContentPane().add(scrollPane);
		
		JTextArea textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
}
