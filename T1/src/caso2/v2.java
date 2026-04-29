package caso2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class v2 extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtDistrito;
	private JTextField txtCodigo;
	private JTextField txtEdad;
	private JTextField txtSueldo;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JTextArea txtS;
	private JButton btnReportar;
	private JButton btnModificar;
	private JMenuBar menuBar;
	private JMenu mnNewMenu;
	private JMenuItem mntmNewMenuItem;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					v2 frame = new v2();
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
	public v2() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 611, 498);
		{
			menuBar = new JMenuBar();
			setJMenuBar(menuBar);
			{
				mnNewMenu = new JMenu("obreros");
				menuBar.add(mnNewMenu);
				{
					mntmNewMenuItem = new JMenuItem("visualizar");
					mntmNewMenuItem.addActionListener(this);
					mnNewMenu.add(mntmNewMenuItem);
				}
			}
		}
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		{
			txtNombre = new JTextField();
			txtNombre.setBounds(107, 36, 96, 18);
			contentPane.add(txtNombre);
			txtNombre.setColumns(10);
		}
		{
			txtApellido = new JTextField();
			txtApellido.setBounds(107, 64, 96, 18);
			contentPane.add(txtApellido);
			txtApellido.setColumns(10);
		}
		{
			txtDistrito = new JTextField();
			txtDistrito.setBounds(107, 92, 96, 18);
			contentPane.add(txtDistrito);
			txtDistrito.setColumns(10);
		}
		{
			txtCodigo = new JTextField();
			txtCodigo.setBounds(319, 36, 96, 18);
			contentPane.add(txtCodigo);
			txtCodigo.setColumns(10);
		}
		{
			txtEdad = new JTextField();
			txtEdad.setBounds(319, 64, 96, 18);
			contentPane.add(txtEdad);
			txtEdad.setColumns(10);
		}
		{
			txtSueldo = new JTextField();
			txtSueldo.setBounds(319, 92, 96, 18);
			contentPane.add(txtSueldo);
			txtSueldo.setColumns(10);
		}
		{
			lblNewLabel = new JLabel("Nombre");
			lblNewLabel.setBounds(20, 41, 44, 12);
			contentPane.add(lblNewLabel);
		}
		{
			lblNewLabel_1 = new JLabel("Apellido");
			lblNewLabel_1.setBounds(20, 67, 44, 12);
			contentPane.add(lblNewLabel_1);
		}
		{
			lblNewLabel_2 = new JLabel("Distrito");
			lblNewLabel_2.setBounds(20, 95, 44, 12);
			contentPane.add(lblNewLabel_2);
		}
		{
			lblNewLabel_3 = new JLabel("Codigo");
			lblNewLabel_3.setBounds(256, 39, 44, 12);
			contentPane.add(lblNewLabel_3);
		}
		{
			lblNewLabel_4 = new JLabel("Edad");
			lblNewLabel_4.setBounds(256, 67, 44, 12);
			contentPane.add(lblNewLabel_4);
		}
		{
			lblNewLabel_5 = new JLabel("Sueldo");
			lblNewLabel_5.setBounds(256, 95, 44, 12);
			contentPane.add(lblNewLabel_5);
		}
		{
			txtS = new JTextArea();
			txtS.setBounds(20, 120, 564, 312);
			contentPane.add(txtS);
		}
		{
			btnReportar = new JButton("Reportar");
			btnReportar.addActionListener(this);
			btnReportar.setBounds(438, 35, 84, 20);
			contentPane.add(btnReportar);
		}
		{
			btnModificar = new JButton("Modificar");
			btnModificar.addActionListener(this);
			btnModificar.setBounds(438, 63, 84, 20);
			contentPane.add(btnModificar);
		}

	}
	
	private Obrero ob;
	
	public void listar() {
	    txtS.setText(
	        "Nombre: " + ob.getNombre() +
	        "\nApellido: " + ob.getApellido() +
	        "\nDistrito: " + ob.getDistrito() +
	        "\nCódigo: " + ob.getCodigo() +
	        "\nEdad: " + ob.getEdad() +
	        "\nSueldo: " + ob.getSueldo()
	    );
	}
	
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnModificar) {
			do_btnModificar_actionPerformed(e);
		}
		if (e.getSource() == btnReportar) {
			do_btnReportar_actionPerformed(e);
		}
		if (e.getSource() == mntmNewMenuItem) {
			do_mntmNewMenuItem_actionPerformed(e);
		}
	}
	protected void do_mntmNewMenuItem_actionPerformed(ActionEvent e) {
		cambios cam = new cambios();
		cam.setVisible(true);
	}
	protected void do_btnReportar_actionPerformed(ActionEvent e) {
		try {
	        ob = new Obrero(
	            txtNombre.getText(),
	            txtApellido.getText(),
	            txtDistrito.getText(),
	            Integer.parseInt(txtCodigo.getText()),
	            Integer.parseInt(txtEdad.getText()),
	            Double.parseDouble(txtSueldo.getText())
	        );

	        listar();

	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(null, "Error en datos");
	    }
	}
	protected void do_btnModificar_actionPerformed(ActionEvent e) {
		try {
	        ob.setSueldo(ob.getSueldo());
	        ob.setEdad(ob.getEdad());

	        JOptionPane.showMessageDialog(null, "Obrero actualizado");

	    } catch (Exception ex) {
	        JOptionPane.showMessageDialog(null, "Error");
	    }
	}
}
