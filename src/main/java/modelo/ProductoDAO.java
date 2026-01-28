package modelo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ProductoDAO {

    private File archivo;

    public ProductoDAO() {
        //el archivo estará en el direcrorio raíz del proyecto
        archivo = new File("productos.txt");
    }

    //metodo para guardar
    public boolean guardarProducto(Producto p) {
        try (FileWriter fw = new FileWriter(archivo, true); BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(p.toString());
            bw.newLine();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    //metodo para listar productos
    public ArrayList<Producto> listarProductos() {
        ArrayList<Producto> lista = new ArrayList<>();
        if (!archivo.exists()) {
            return lista;
        }
        try (FileReader fr = new FileReader(archivo); BufferedReader br = new BufferedReader(fr)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 4) {
                    Producto p = new Producto(
                            partes[0],
                            partes[1],
                            Double.parseDouble(partes[2]),
                            Integer.parseInt(partes[3]));
                    lista.add(p);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
