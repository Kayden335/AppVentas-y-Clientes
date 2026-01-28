/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.Cliente;
import modelo.ClienteDAO;
import vista.VistaCliente;

/**
 *
 * @author Lenovo
 */
public class ControladorCliente implements ActionListener {

    private VistaCliente vista;
    private ClienteDAO modelo;

    public ControladorCliente(VistaCliente vista, ClienteDAO modelo) {
        this.vista = vista;
        this.modelo = modelo;
        vista.addBtnGuardarListener(this);
        vista.addBtnListarListener(this);
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getActionCommand().equals("Guardar")) {
            Cliente c = new Cliente(
                    vista.getCedula(),
                    vista.getNombre(),
                    vista.getCorreo(),
                    vista.getTelefono()
            );
            if (modelo.guardarCliente(c)) {
                JOptionPane.showMessageDialog(null, "Cliente guardado");
                vista.limpiarCampos();
            }
        }

        if (e.getActionCommand().equals("Listar")) {
            ArrayList<Cliente> lista = modelo.listarClientes();
            vista.mostrarClientes(lista);
        }
    }
}


