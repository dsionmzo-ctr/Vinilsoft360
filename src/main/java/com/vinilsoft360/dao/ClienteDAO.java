package com.vinilsoft360.dao;

import com.vinilsoft360.config.Conexion;
import com.vinilsoft360.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClienteDAO {

    // INSERTAR
    public void insertarCliente(Cliente cliente) {

        String sql = "INSERT INTO clientes(nombre, telefono, direccion) VALUES (?, ?, ?)";

        try {

            Connection conexion = Conexion.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getDireccion());

            ps.executeUpdate();

            System.out.println("Cliente registrado correctamente.");

            ps.close();
            conexion.close();

        } catch (Exception e) {

            System.out.println("Error al registrar el cliente.");
            e.printStackTrace();

        }

    }

    // CONSULTAR
    public void listarClientes() {

        String sql = "SELECT * FROM clientes";

        try {

            Connection conexion = Conexion.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("===== LISTA DE CLIENTES =====");

            while (rs.next()) {

                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Teléfono: " + rs.getString("telefono"));
                System.out.println("Dirección: " + rs.getString("direccion"));
                System.out.println("----------------------------");

            }

            rs.close();
            ps.close();
            conexion.close();

        } catch (Exception e) {

            System.out.println("Error al consultar clientes.");
            e.printStackTrace();

        }

    }

    // ACTUALIZAR
    public void actualizarCliente(Cliente cliente) {

        String sql = "UPDATE clientes SET nombre=?, telefono=?, direccion=? WHERE id=?";

        try {

            Connection conexion = Conexion.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getDireccion());
            ps.setInt(4, cliente.getId());

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println("Cliente actualizado correctamente.");

            } else {

                System.out.println("Cliente no encontrado.");

            }

            ps.close();
            conexion.close();

        } catch (Exception e) {

            System.out.println("Error al actualizar cliente.");
            e.printStackTrace();

        }

    }
 // ELIMINAR
    public void eliminarCliente(int id) {

        String sql = "DELETE FROM clientes WHERE id=?";

        try {

            Connection conexion = Conexion.conectar();

            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {

                System.out.println("Cliente eliminado correctamente.");

            } else {

                System.out.println("No existe un cliente con ese ID.");

            }

            ps.close();
            conexion.close();

        } catch (Exception e) {

            System.out.println("Error al eliminar cliente.");
            e.printStackTrace();

        }

    }

}