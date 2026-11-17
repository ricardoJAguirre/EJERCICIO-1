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
 * Pregunta 1: Farmacia - Locion Spray Para Peinar (200 ml) con descuento "15%+7%".
 */
public class Pregunta1 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private JLabel lblTitulo;
	private JLabel lblPrecio;
	private JLabel lblCantidad;
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scpScroll;
	private JTextArea txtScp;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Pregunta1 frame = new Pregunta1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public Pregunta1() {
		setTitle("Pregunta 1 - Farmacia");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 490, 360);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblTitulo = new JLabel("Loción Spray Para Peinar (200 ml) - Descuento 15% + 7%");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblTitulo.setBounds(20, 10, 420, 25);
		contentPane.add(lblTitulo);

		lblPrecio = new JLabel("Precio del frasco (S/)");
		lblPrecio.setBounds(20, 50, 160, 25);
		contentPane.add(lblPrecio);

		txtPrecio = new JTextField();
		txtPrecio.setBounds(190, 50, 110, 25);
		contentPane.add(txtPrecio);

		lblCantidad = new JLabel("Cantidad de frascos");
		lblCantidad.setBounds(20, 85, 160, 25);
		contentPane.add(lblCantidad);

		txtCantidad = new JTextField();
		txtCantidad.setBounds(190, 85, 110, 25);
		contentPane.add(txtCantidad);

		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(330, 50, 100, 25);
		contentPane.add(btnProcesar);

		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(330, 85, 100, 25);
		contentPane.add(btnBorrar);
		
		scpScroll = new JScrollPane();
		scpScroll.setBounds(10, 125, 454, 185);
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
		double precio, importeCompra, descuento1, descuento2, descuentoTotal, importePagar;
		int cantidad, paquetes;

		try {
			// Entrada de datos
			precio = Double.parseDouble(txtPrecio.getText().trim());
			cantidad = Integer.parseInt(txtCantidad.getText().trim());

			// Proceso de cálculo
			importeCompra = precio * cantidad;
			descuento1 = 0.15 * importeCompra;
			descuento2 = 0.07 * (importeCompra - descuento1);
			descuentoTotal = descuento1 + descuento2;
			importePagar = importeCompra - descuentoTotal;
			paquetes = 2 * cantidad;

			// Salida de resultados
			txtScp.setText("  Importe de compra \t : " +String.format(Locale.US, "%.2f", importeCompra)+"\n") ;
			txtScp.append("  Importe de descuento total \t : " +String.format(Locale.US, "%.2f", descuentoTotal)+"\n");
			txtScp.append("  Importe a pagar \t : " +String.format(Locale.US, "%.2f", importePagar)+"\n");
			txtScp.append("  Cantidad de pañitos  \t : " + paquetes +"\n");
			
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(this,
					"Ingrese un precio (número) y una cantidad (número entero) válidos.",
					"Dato incorrecto", JOptionPane.ERROR_MESSAGE);
			txtPrecio.requestFocus();
		}
	}

	protected void actionPerformedBtnBorrar(ActionEvent e) {
		txtPrecio.setText("");
		txtCantidad.setText("");
		txtScp.setText("");
		txtPrecio.requestFocus();
	}
}
