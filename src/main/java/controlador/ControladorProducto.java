
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.Producto;
import modelo.ProductoDAO;
import vista.VistaProducto;

public class ControladorProducto implements ActionListener{
    private VistaProducto vista;
    private ProductoDAO modeloDAO;

    public ControladorProducto(VistaProducto vista, ProductoDAO modeloDAO) {
        this.vista = vista;
        this.modeloDAO = modeloDAO;
        this.vista.addBtnGuardarListener(this);
        this.vista.addBtnListarListener(this);
    }
    
    public void iniciar(){
        vista.setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        // boton guardar
        if(e.getActionCommand().equals("Guardar")){
            try{
                String codigo = vista.getCodigo();
                String nombre = vista.getNombre();
                double precio = vista.getPrecio();
                int stock = vista.getStock();
                Producto p = new Producto(codigo, nombre, precio, stock);
                if(modeloDAO.guardarProducto(p)){
                    JOptionPane.showMessageDialog(null, "Producto guardado en el archivo");
                    vista.limpiarCampos();
                }else{
                    JOptionPane.showMessageDialog(null, "Error al guardar");
                }
            }catch(NumberFormatException ex){
                JOptionPane.showMessageDialog(null, "Verificar que precio y stock sean numeros");
            }
        }
        // boton listar
        if(e.getActionCommand().equals("Listar")){
            ArrayList<Producto> lista = modeloDAO.listarProductos();
            vista.mostrarDatosTabla(lista);
        }
    }
    
    
    
    
}
