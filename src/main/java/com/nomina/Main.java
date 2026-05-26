/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.nomina;

import com.nomina.model.Empleado;
import com.nomina.model.EmpleadoAsalariado;
import com.nomina.model.EmpleadoComision;
import com.nomina.model.EmpleadoPorHoras;
import com.nomina.model.EmpleadoTemporal;
import com.nomina.service.NominaService;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class Main {

    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new EmpleadoAsalariado("Carlos", 3000000, 6));
        empleados.add(new EmpleadoPorHoras("Ana", 15000, 45, 2, true));
        empleados.add(new EmpleadoComision("Luis", 1000000, 25000000, 0.05));
        empleados.add(new EmpleadoTemporal("Pedro", 1800000));

        NominaService servicio = new NominaService();

        servicio.mostrarNomina(empleados);
        
        System.out.println("=== SISTEMA DE NOMINA ===");
        System.out.println("TOTAL NÓMINA: " + servicio.calcularTotalNomina(empleados));
    }
}
