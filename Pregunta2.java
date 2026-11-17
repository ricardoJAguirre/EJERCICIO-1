package examen;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Pregunta 2: Reparto del monto de inversion entre cinco marcas de scooter electricos.
 */
public class Pregunta2 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private JLabel lblTitulo;
	private JLabel lblMonto;
	private JTextField txtMonto;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scpScroll;
	private JTextArea txtScp;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Pregunta2 frame = new Pregunta2();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Pregunta2() {
		setTitle("Pregunta 2 - Scooters eléctricos");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 470, 400);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblTitulo = new JLabel("Reparto del monto de inversión por marca");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTitulo.setBounds(20, 10, 420, 25);
		contentPane.add(lblTitulo);

		lblMonto = new JLabel("Monto a repartir (S/)");
		lblMonto.setBounds(20, 68, 150, 25);
		contentPane.add(lblMonto);

		txtMonto = new JTextField();
		txtMonto.setBounds(180, 68, 120, 25);
		contentPane.add(txtMonto);

		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(330, 50, 100, 25);
		contentPane.add(btnProcesar);

		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(330, 85, 100, 25);
		contentPane.add(btnBorrar);
		
		scpScroll = new JScrollPane();
		scpScroll.setBounds(20, 141, 424, 209);
		contentPane.add(scpScroll);
		
		txtScp = new JTextArea();
		scpScroll.setViewportView(txtScp);
	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			actionPerformedBtnBorrar(e);
		}
		if (e.getSource() == btnProcesar) {
			actionPerformedBtnProcesar(e);
		}
	}

	protected void actionPerformedBtnProcesar(ActionEvent e) {
		// Declaración de variables
		double monto, evercross, ninebot, xiaomi, segway, hiley;

		try {
			// Entrada de datos
			monto = Double.parseDouble(txtMonto.getText().trim());

			// Proceso de cálculo (se calcula primero lo que no depende de otras marcas)
			xiaomi = 0.15 * monto;
			hiley = 0.08 * xiaomi;
			ninebot = 0.35 * (xiaomi + hiley);
			evercross = 0.65 * ninebot;
			segway = monto - (evercross + ninebot + xiaomi + hiley);

			// Salida de resultados
			txtScp.setText(" Evercroos \t : "+String.format(Locale.US, "%.2f", evercross)+"\n");
			txtScp.append(" Ninebot \t : "+String.format(Locale.US, "%.2f", ninebot)+"\n");
			txtScp.append(" Hiley \t : "+String.format(Locale.US, "%.2f", hiley)+"\n");
			txtScp.append(" Xiaomi \t : "+String.format(Locale.US, "%.2f", xiaomi)+"\n");
			txtScp.append(" Segway \t : "+String.format(Locale.US, "%.2f", segway)+"\n");
			
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this, "Ingrese un monto (número) válido.",
					"Dato incorrecto", JOptionPane.ERROR_MESSAGE);
			txtMonto.requestFocus();
		}
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		txtMonto.setText("");
		txtScp.setText("");
		txtMonto.requestFocus();
	}
}
