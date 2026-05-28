/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.*;
import java.util.ArrayList;

/**
 *
 * @author jmari
 */
public class ControladorCuenta {

    private Banco banco;

    public ControladorCuenta(Banco banco) {
        this.banco = banco;
    }

    /*
     * Nombre del método: crearCuenta
     * Parámetros recibidos: numero, tipo, saldo, clave, titular (Cliente)
     * Tipo de retorno: Cuenta
     * Descripción: Crea una nueva cuenta bancaria asociada a un cliente titular
     */
    public Cuenta crearCuenta(int numero, String tipo, double saldo, String clave, Cliente titular) {
        if (buscarCuenta(numero) == null) {
            try {
                Cuenta cuenta = new Cuenta(numero, tipo, saldo, clave, titular);
                banco.getLstCuentas().add(cuenta);
                return cuenta;
            } catch (Exception ex) {
                System.out.println("Error al crear cuenta: " + ex.getMessage());
                return null;
            }
        } else {
            System.out.println("La cuenta ya existe: " + numero);
            return null;
        }
    }

    /*
     * Nombre del método: buscarCuenta
     * Parámetros recibidos: numero
     * Tipo de retorno: Cuenta
     * Descripción: Busca una cuenta por su número
     */
    public Cuenta buscarCuenta(int numero) {
        for (Cuenta cuenta : banco.getLstCuentas()) {
            if (cuenta.getNumero() == numero) {
                return cuenta;
            }
        }
        return null;
    }

    /*
     * Nombre del método: borrarCuenta
     * Parámetros recibidos: numero
     * Tipo de retorno: boolean
     * Descripción: Elimina una cuenta por su número
     */
    public boolean borrarCuenta(int numero) {
        try {
            Cuenta cuenta = buscarCuenta(numero);
            if (cuenta == null) {
                return false;
            }
            banco.getLstCuentas().remove(cuenta);
            return true;
        } catch (Exception ex) {
            System.out.println("Error al borrar cuenta: " + ex.getMessage());
            return false;
        }
    }

    /*
     * Nombre del método: actualizarCuenta
     * Parámetros recibidos: numero, tipo, saldo, clave, titular (Cliente)
     * Tipo de retorno: boolean
     * Descripción: Actualiza los datos de una cuenta existente
     */
    public boolean actualizarCuenta(int numero, String tipo, double saldo, String clave, Cliente titular) {
        Cuenta cuenta = buscarCuenta(numero);
        if (cuenta != null) {
            try {
                cuenta.setTipo(tipo);
                cuenta.setSaldo(saldo);
                cuenta.setClave(clave);
                cuenta.setTitular(titular);
                return true;
            } catch (Exception ex) {
                System.out.println("Error al actualizar cuenta: " + ex.getMessage());
                return false;
            }
        } else {
            System.out.println("La cuenta no existe: " + numero);
            return false;
        }
    }

    /*
     * Nombre del método: getCuentasPorTitular
     * Parámetros recibidos: documento del cliente
     * Tipo de retorno: ArrayList<Cuenta>
     * Descripción: Retorna todas las cuentas asociadas a un cliente
     */
    public ArrayList<Cuenta> getCuentasPorTitular(String documento) {
        ArrayList<Cuenta> cuentasTitular = new ArrayList<>();
        for (Cuenta cuenta : banco.getLstCuentas()) {
            if (cuenta.getTitular().getDocumento().equals(documento)) {
                cuentasTitular.add(cuenta);
            }
        }
        return cuentasTitular;
    }
}
