 package com.vinilsoft360.main;

import com.vinilsoft360.dao.ClienteDAO;
import com.vinilsoft360.model.Cliente;

public class Principal {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        cliente.setNombre("Carlos Gómez");
        cliente.setTelefono("3001234567");
        cliente.setDireccion("Medellín");

        ClienteDAO dao = new ClienteDAO();

        // INSERTAR
        dao.insertarCliente(cliente);

        // CONSULTAR
        dao.listarClientes();

        // ACTUALIZAR
        cliente.setId(1);
        cliente.setNombre("Carlos Gómez Actualizado");
        cliente.setTelefono("3111111111");
        cliente.setDireccion("Medellín");

        dao.actualizarCliente(cliente);

        // CONSULTAR NUEVAMENTE
        dao.listarClientes();

        // ELIMINAR
        dao.eliminarCliente(1);
    }
}
