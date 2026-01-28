/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package appventas;

import controlador.ControladorProducto;
import controlador.ControladorCliente;
import modelo.ProductoDAO;
import modelo.ClienteDAO;
import vista.VistaProducto;
import vista.VistaCliente;

public class AppVentas {

    public static void main(String[] args) {

        // Productos
        VistaProducto vistaProducto = new VistaProducto();
        ProductoDAO modeloProducto = new ProductoDAO();
        ControladorProducto controladorProducto =
        new ControladorProducto(vistaProducto, modeloProducto);
        controladorProducto.iniciar();

        //Clientes
        VistaCliente vistaCliente = new VistaCliente();
        ClienteDAO modeloCliente = new ClienteDAO();
        ControladorCliente controladorCliente =
        new ControladorCliente(vistaCliente, modeloCliente);
        controladorCliente.iniciar();
    }
}
