/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.io.*;
import java.util.ArrayList;
/**
 *
 * @author Lenovo
 */
public class ClienteDAO {
    
    private File archivo;

    public ClienteDAO() {
        archivo = new File("clientes.txt");
    }

    public boolean guardarCliente(Cliente c) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo, true))) {
            bw.write(c.toString());
            bw.newLine();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public ArrayList<Cliente> listarClientes() {
        ArrayList<Cliente> lista = new ArrayList<>();
        if (!archivo.exists()) return lista;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] p = linea.split(",");
                if (p.length == 4) {
                    lista.add(new Cliente(p[0], p[1], p[2], p[3]));
                }
            }
        } catch (IOException e) {
        }
        return lista;
    }
}

