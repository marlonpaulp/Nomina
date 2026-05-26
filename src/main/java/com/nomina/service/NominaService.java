/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.nomina.service;

import com.nomina.model.Empleado;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class NominaService {
    
     public double calcularTotalNomina(List<Empleado> empleados) {
        double total = 0;

        for (Empleado emp : empleados) {
            total += emp.calcularSalarioNeto();
        }

        return total;
    }

    public void mostrarNomina(List<Empleado> empleados) {
        for (Empleado emp : empleados) {
            System.out.println("Empleado: " + emp.nombre);
            System.out.println("Salario Neto: " + emp.calcularSalarioNeto());
            System.out.println("---------------------------");
        }
    }
}
