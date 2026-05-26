/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.nomina;

import com.nomina.model.Empleado;
import com.nomina.model.EmpleadoAsalariado;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author USUARIO
 */
public class EmpleadoTest {
    
     @Test
    public void testSalarioAsalariado() {
        Empleado emp = new EmpleadoAsalariado("Carlos", 2000000, 6);

        double salario = emp.calcularSalario();

        assertTrue(salario > 2000000);
    }

    @Test
    public void testSalarioNetoNoNegativo() {
        Empleado emp = new EmpleadoAsalariado("Pedro", 1000000, 1);

        double neto = emp.calcularSalarioNeto();

        assertTrue(neto >= 0);
    }
}
