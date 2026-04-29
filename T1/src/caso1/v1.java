package caso1;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;

public class v1 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtPlaca;
	private JTextField txtMarca;
	private JTextField txtModelo;
	private JTextField txtKilometraje;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JButton btnAdicionar;
	private JButton btnReportar;
	private JButton btnModificar;
	private JButton btnConsultar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					v1 frame = new v1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public v1() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 498, 494);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			txtPlaca = new JTextField();
			txtPlaca.setBounds(106, 10, 96, 18);
			contentPane.add(txtPlaca);
			txtPlaca.setColumns(10);
		}
		{
			txtMarca = new JTextField();
			txtMarca.setBounds(106, 38, 96, 18);
			contentPane.add(txtMarca);
			txtMarca.setColumns(10);
		}
		{
			txtModelo = new JTextField();
			txtModelo.setBounds(106, 66, 96, 18);
			contentPane.add(txtModelo);
			txtModelo.setColumns(10);
		}
		{
			txtKilometraje = new JTextField();
			txtKilometraje.setBounds(106, 94, 96, 18);
			contentPane.add(txtKilometraje);
			txtKilometraje.setColumns(10);
		}
		{
			lblNewLabel = new JLabel("Placa");
			lblNewLabel.setBounds(17, 13, 44, 12);
			contentPane.add(lblNewLabel);
		}
		{
			lblNewLabel_1 = new JLabel("Marca");
			lblNewLabel_1.setBounds(17, 41, 44, 12);
			contentPane.add(lblNewLabel_1);
		}
		{
			lblNewLabel_2 = new JLabel("Modelo");
			lblNewLabel_2.setBounds(17, 69, 44, 12);
			contentPane.add(lblNewLabel_2);
		}
		{
			lblNewLabel_3 = new JLabel("Kilometraje");
			lblNewLabel_3.setBounds(17, 97, 79, 12);
			contentPane.add(lblNewLabel_3);
		}
		{
			btnAdicionar = new JButton("Adicionar");
			btnAdicionar.addActionListener(this);
			btnAdicionar.setBounds(262, 9, 84, 20);
			contentPane.add(btnAdicionar);
		}
		{
			btnReportar = new JButton("Reportar");
			btnReportar.addActionListener(this);
			btnReportar.setBounds(262, 37, 84, 20);
			contentPane.add(btnReportar);
		}
		{
			btnModificar = new JButton("Modificar");
			btnModificar.addActionListener(this);
			btnModificar.setBounds(262, 65, 84, 20);
			contentPane.add(btnModificar);
		}
		{
			btnConsultar = new JButton("Consultar");
			btnConsultar.addActionListener(this);
			btnConsultar.setBounds(262, 93, 84, 20);
			contentPane.add(btnConsultar);
		}
		{
			txtS = new JTextArea();
			txtS.setBounds(17, 132, 457, 315);
			contentPane.add(txtS);
		}
		{
			btnEliminar = new JButton("Eliminar");
			btnEliminar.addActionListener(this);
			btnEliminar.setBounds(371, 10, 84, 20);
			contentPane.add(btnEliminar);
		}

	}
	
	private ArregloTaxis at = new ArregloTaxis();
	private JTextArea txtS;
	private JButton btnEliminar;
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnEliminar) {
			do_btnEliminar_actionPerformed(e);
		}
		if (e.getSource() == btnConsultar) {
			do_btnConsultar_actionPerformed(e);
		}
		if (e.getSource() == btnModificar) {
			do_btnModificar_actionPerformed(e);
		}
		if (e.getSource() == btnReportar) {
			do_btnReportar_actionPerformed(e);
		}
		if (e.getSource() == btnAdicionar) {
			do_btnAdicionar_actionPerformed(e);
		}
	}
	
	protected void do_btnAdicionar_actionPerformed(ActionEvent e) {
		try {			
			int placa = Integer.parseInt(txtPlaca.getText());
	        String marca = txtMarca.getText();
	        String modelo = txtModelo.getText();
	        double km = Double.parseDouble(txtKilometraje.getText());
	        
	        if (at.buscar(placa) != null) {
	            JOptionPane.showMessageDialog(null, "Placa repetida");
	            return;
	        }
	        
	        taxi nuevo = new taxi(placa, marca, modelo, km);
	        at.adicionar(nuevo);

	        JOptionPane.showMessageDialog(null, "Taxi agregado");	        
		}
		catch (Exception ex){
			JOptionPane.showMessageDialog(null, "Error en datos");
		}
	}
	protected void do_btnReportar_actionPerformed(ActionEvent e) {
		try {
			txtS.setText("");
			for(int i = 0; i < at.tamaño(); i++) {
				taxi t = at.obtener(i);
				txtS.append("Placa: " + t.getPlaca() + "\n");
				txtS.append("Marca: " + t.getMarca() + "\n");
				txtS.append("Modelo: " + t.getModelo() + "\n");
				txtS.append("Kilometraje: " + t.getKilometraje() + "\n");
			}
			
			txtS.append("\nCantidad: " + at.tamaño());
	        txtS.append("\nPromedio KM: " + at.PromedioKilometraje());
		}
		catch (Exception ex){
	        JOptionPane.showMessageDialog(null, "Error en datos");
		}
	}
	protected void do_btnModificar_actionPerformed(ActionEvent e) {
		try {
			if (txtPlaca.getText().isEmpty() || 
					txtMarca.getText().isEmpty() || 
					txtModelo.getText().isEmpty() || 
					txtKilometraje.getText().isEmpty()) {
		            JOptionPane.showMessageDialog(null, "Complete todos los campos");
		            return;
		        }
			
			int placa = Integer.parseInt(txtPlaca.getText());

	        // Buscar taxi
	        taxi t = at.buscar(placa);

	        if (t == null) {
	            JOptionPane.showMessageDialog(null, "Taxi no encontrado");
	            return;
	        }

	        // Modificar datos
	        t.setMarca(txtMarca.getText());
	        t.setModelo(txtModelo.getText());
	        t.setKilometraje(Double.parseDouble(txtKilometraje.getText()));

	        JOptionPane.showMessageDialog(null, "Taxi modificado correctamente");
		}
		catch (Exception ex){
			JOptionPane.showMessageDialog(null, "Error al reportar");
		}
	}
	protected void do_btnConsultar_actionPerformed(ActionEvent e) {
		try {
			int placa = Integer.parseInt(txtPlaca.getText());

	        taxi t = at.buscar(placa);

	        txtS.setText("");

	        if (t != null) {
	            txtS.append("Placa: " + t.getPlaca() + "\n");
	            txtS.append("Marca: " + t.getMarca() + "\n");
	            txtS.append("Modelo: " + t.getModelo() + "\n");
	            txtS.append("Kilometraje: " + t.getKilometraje() + "\n");
	        } else {
	            JOptionPane.showMessageDialog(null, "Taxi no encontrado");
	        }
		}
		catch (Exception ex){
			JOptionPane.showMessageDialog(null, "Error en datos");
		}
	}
	protected void do_btnEliminar_actionPerformed(ActionEvent e) {
		try {
			int placa = Integer.parseInt(txtPlaca.getText());

	        taxi t = at.buscar(placa);

	        if (t != null) {
	            at.eliminar(t);
	            JOptionPane.showMessageDialog(null, "Taxi eliminado correctamente");
	        } else {
	            JOptionPane.showMessageDialog(null, "Taxi no encontrado");
	        }
		} 
		catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "Error en datos");
		}
	}
}
