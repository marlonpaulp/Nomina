/**
 * Clase abstracta que representa un empleado dentro del sistema de nómina.
 * Define la estructura base para el cálculo de salarios, deducciones y salario neto.
 */
package com.nomina.model;
public abstract class Empleado {
    public String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public abstract double calcularSalario();

    public double calcularDeducciones(double salarioBruto) {
        double saludPension = salarioBruto * 0.04;
        double arl = salarioBruto * 0.01;
        return saludPension + arl;
    }

    public double calcularSalarioNeto() {
       double salarioBruto = calcularSalario();
    double totalDeducciones = calcularDeducciones(salarioBruto);
    double salarioNeto = salarioBruto - totalDeducciones;

    return Math.max(salarioNeto, 0);
    }
}
