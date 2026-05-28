/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.time.LocalDate;
import modelo.*;

/**
 *
 * @author jmari
 */
public class ControladorBanco {

    private Banco banco;
    private ControladorCuenta controladorCuenta;

    public ControladorBanco() {
        banco = new Banco();
        controladorCuenta = new ControladorCuenta(banco);
    }

    public Banco getBanco() {
        return banco;
    }

    public ControladorCuenta getControladorCuenta() {
        return controladorCuenta;
    }

    // ===================== CLIENTES =====================

    /*
     * Nombre del método: crearCliente
     * Parámetros recibidos: Documento, Nombre, Correo, Fecha Nacimiento, Estatura, Tipo
     * Tipo de retorno: Cliente
     * Descripción: Crear un nuevo cliente
     */
    public Cliente crearCliente(String tipo, String documento, String nombre, String correo, String telefono, int diaNacimiento, int mesNacimiento, int anioNacimiento, double estatura) {

        if (buscarCliente(documento) == null) {
            try {
                LocalDate fechaNacimiento = LocalDate.of(anioNacimiento, mesNacimiento, diaNacimiento);
                Cliente cliente = new Cliente(tipo, documento, nombre, correo, telefono, fechaNacimiento, estatura);
                banco.getLstClientes().add(cliente);
                return cliente;
            } catch (Exception ex) {
                System.out.println("error al crear cliente: " + ex.getMessage());
                return null;
            }
        } else {
            System.out.println("El cliente ya existe: " + documento);
            return null;
        }
    }

    /*
     * Nombre del método: buscarCliente
     * Parámetros recibidos: Documento
     * Tipo de retorno: Cliente
     * Descripción: Buscar un cliente
     */
    public Cliente buscarCliente(String documento) {
        for (Cliente cliente : banco.getLstClientes()) {
            if (documento.equals(cliente.getDocumento())) {
                return cliente;
            }
        }
        return null;
    }

    /*
     * Nombre del método: borrarCliente
     * Parámetros recibidos: Documento
     * Tipo de retorno: boolean
     * Descripción: Borrar un cliente
     */
    public boolean borrarCliente(String documento) {
        try {
            Cliente cliente = buscarCliente(documento);
            if (cliente == null) {
                return false;
            }
            banco.getLstClientes().remove(cliente);
            return true;
        } catch (Exception ex) {
            System.out.println("Error al borrar cliente: " + ex.getMessage());
            return false;
        }
    }

    /*
     * Nombre del método: actualizarCliente
     * Parámetros recibidos: Documento, Nombre, Correo, Fecha Nacimiento, Estatura, Tipo
     * Tipo de retorno: boolean
     * Descripción: Editar la información un cliente
     */
    public boolean actualizarCliente(String tipo, String documento, String nombre, String correo, String telefono, int diaNacimiento, int mesNacimiento, int anioNacimiento, double estatura) {

        Cliente cliente = buscarCliente(documento);

        if (cliente != null) {
            try {
                LocalDate fechaNacimiento = LocalDate.of(anioNacimiento, mesNacimiento, diaNacimiento);
                cliente.setNombre(nombre);
                cliente.setFechaNacimiento(fechaNacimiento);
                cliente.setCorreo(correo);
                cliente.setTipo(tipo);
                cliente.setTelefono(telefono);
                return true;
            } catch (Exception ex) {
                System.out.println("error al crear cliente: " + ex.getMessage());
                return false;
            }
        } else {
            System.out.println("El cliente no existe: " + documento);
            return false;
        }
    }

    // ===================== CUENTAS (delegadas al ControladorCuenta) =====================

    public Cuenta crearCuenta(int numero, String tipo, double saldo, String clave, String documentoTitular) {
        Cliente titular = buscarCliente(documentoTitular);
        if (titular == null) {
            System.out.println("Titular no encontrado: " + documentoTitular);
            return null;
        }
        return controladorCuenta.crearCuenta(numero, tipo, saldo, clave, titular);
    }

    public Cuenta buscarCuenta(int numero) {
        return controladorCuenta.buscarCuenta(numero);
    }

    public boolean borrarCuenta(int numero) {
        return controladorCuenta.borrarCuenta(numero);
    }

    public boolean actualizarCuenta(int numero, String tipo, double saldo, String clave, String documentoTitular) {
        Cliente titular = buscarCliente(documentoTitular);
        if (titular == null) {
            System.out.println("Titular no encontrado: " + documentoTitular);
            return false;
        }
        return controladorCuenta.actualizarCuenta(numero, tipo, saldo, clave, titular);
    }
}
