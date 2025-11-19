package crud;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Toolkit;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JSpinner;
import javax.swing.JButton;
import javax.swing.ImageIcon;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PantallaProducto {

	private JFrame frmCrudProductos;
	private JTextField txtNombre;
	private JTextField txtMarca;
	private JLabel lblPrecio;
	private JLabel lblStock;

	private JSpinner spnPrecio;
	private JSpinner spnStock;
	private JButton btnCargar;
	private JButton btnAgregar;
	Producto p = new Producto();
	private JTextField txtIdProducto;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaProducto window = new PantallaProducto();
					window.frmCrudProductos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public PantallaProducto() {
		frmCrudProductos = new JFrame();
		frmCrudProductos.setTitle("CRUD PRODUCTOS");
		frmCrudProductos.setIconImage(
				Toolkit.getDefaultToolkit().getImage(PantallaProducto.class.getResource("/crud/1822045.png")));
		frmCrudProductos.setBounds(100, 100, 750, 381);
		frmCrudProductos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmCrudProductos.getContentPane().setLayout(null);

		JLabel lblNombre = new JLabel("NOMBRE");
		lblNombre.setBounds(53, 54, 119, 34);
		frmCrudProductos.getContentPane().add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(175, 54, 186, 34);
		frmCrudProductos.getContentPane().add(txtNombre);
		txtNombre.setColumns(10);

		JLabel lblMarca = new JLabel("MARCA");
		lblMarca.setBounds(53, 95, 119, 34);
		frmCrudProductos.getContentPane().add(lblMarca);

		txtMarca = new JTextField();
		txtMarca.setColumns(10);
		txtMarca.setBounds(175, 95, 186, 34);
		frmCrudProductos.getContentPane().add(txtMarca);

		lblPrecio = new JLabel("PRECIO");
		lblPrecio.setBounds(53, 140, 119, 34);
		frmCrudProductos.getContentPane().add(lblPrecio);

		lblStock = new JLabel("STOCK");
		lblStock.setBounds(53, 185, 119, 34);
		frmCrudProductos.getContentPane().add(lblStock);

		spnPrecio = new JSpinner();
		spnPrecio.setBounds(175, 140, 154, 34);
		frmCrudProductos.getContentPane().add(spnPrecio);

		spnStock = new JSpinner();
		spnStock.setBounds(175, 185, 154, 34);
		frmCrudProductos.getContentPane().add(spnStock);

		btnAgregar = new JButton("Agregar");
		btnAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					Producto p = new Producto(Integer.parseInt(txtIdProducto.getText().toString()), txtNombre.getText(),
							txtMarca.getText(), Integer.parseInt(spnPrecio.getValue().toString()),
							Integer.parseInt(spnStock.getValue().toString()));
					if (p.insertarProducto()) {
						JOptionPane.showMessageDialog(null, "SE INSERTO CORRECTAMENTE");
						limpiarCampos();
					} else {
						JOptionPane.showMessageDialog(null, "ERROR AL INSERTAR");
					}

				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null, "ERROR AL INSERTAR");
				}
			}
		});
		btnAgregar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnAgregar.setIcon(null);
		btnAgregar.setBounds(53, 274, 119, 53);
		frmCrudProductos.getContentPane().add(btnAgregar);

		btnCargar = new JButton("Cargar");
		btnCargar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int idProducto = Integer.parseInt(JOptionPane.showInputDialog(null, "Id a Cargar?").toString());
					p.setIdProducto(idProducto);
					if (p.cargarProducto()) {
						txtIdProducto.setText(""+p.getIdProducto());
						txtNombre.setText(p.getNombre());
						txtMarca.setText(p.getMarca());
						spnPrecio.setValue(p.getPrecio());
						spnStock.setValue(p.getStock());
						JOptionPane.showMessageDialog(null, "SE CARGO CORRECTAMENTE");
					} else {
						JOptionPane.showMessageDialog(null, "ERROR AL CARGAR");
					}
				} catch (Exception e2) {
					e2.printStackTrace();
					JOptionPane.showMessageDialog(null, "ERROR AL CARGAR");
				}
			}
		});
		btnCargar.setIcon(null);
		btnCargar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnCargar.setBounds(182, 274, 119, 53);
		frmCrudProductos.getContentPane().add(btnCargar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					int idProducto = Integer.parseInt(JOptionPane.showInputDialog(null, "Id a Cargar?").toString());
					p.setIdProducto(idProducto);
					if (p.eliminarProducto()) {
						JOptionPane.showMessageDialog(null, "SE ELIMINO CORRECTAMENTE");
					} else {
						JOptionPane.showMessageDialog(null, "ERROR AL ELIMINAR");
					}
				} catch (Exception e2) {
					e2.printStackTrace();
					JOptionPane.showMessageDialog(null, "ERROR AL ELIMINAR");
				}
			}
		});
		btnEliminar.setIcon(null);
		btnEliminar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnEliminar.setBounds(321, 274, 119, 53);
		frmCrudProductos.getContentPane().add(btnEliminar);

		JButton btnActualizar = new JButton("Actualizar");
		btnActualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					p.setIdProducto(Integer.parseInt(txtIdProducto.getText().toString()));
					p.setNombre(txtNombre.getText());
					p.setMarca(txtMarca.getText());
					p.setPrecio(Integer.parseInt(spnPrecio.getValue().toString()));
					p.setStock(Integer.parseInt(spnStock.getValue().toString()));
					if (p.actualizarProducto()) {
						JOptionPane.showMessageDialog(null, "SE ACTUALIZO CORRECTAMENTE");
						limpiarCampos();
					} else {
						JOptionPane.showMessageDialog(null, "ERROR AL ACTUALIZAR");
					}

				} catch (Exception e2) {
					JOptionPane.showMessageDialog(null, "ERROR AL ACTUALIZAR");
				}
			}
		});
		btnActualizar.setIcon(null);
		btnActualizar.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnActualizar.setBounds(450, 274, 141, 53);
		frmCrudProductos.getContentPane().add(btnActualizar);

		JLabel lblIdProducto = new JLabel("ID PRODUCTO");
		lblIdProducto.setBounds(53, 9, 119, 34);
		frmCrudProductos.getContentPane().add(lblIdProducto);

		txtIdProducto = new JTextField();
		txtIdProducto.setColumns(10);
		txtIdProducto.setBounds(175, 9, 186, 34);
		frmCrudProductos.getContentPane().add(txtIdProducto);
	}

	public void limpiarCampos() {
		txtIdProducto.setText("");
		txtNombre.setText("");
		txtMarca.setText("");
		spnPrecio.setValue(0);
		spnStock.setValue(0);
	}
}
